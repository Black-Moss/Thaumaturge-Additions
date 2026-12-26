package com.blackmoss.thaumaturgeadditions.banner;

import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.renderer.texture.atlas.SpriteSource;
import net.minecraft.client.renderer.texture.atlas.SpriteSourceType;
import net.minecraft.resources.FileToIdConverter;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import org.jspecify.annotations.NonNull;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

public record AspectSpriteSource() implements SpriteSource {
    public static final ResourceLocation ID = ThaumaturgeAdditions.id("aspect_sprites");
    public static final MapCodec<AspectSpriteSource> CODEC = MapCodec.unit(new AspectSpriteSource());
    public static final SpriteSourceType TYPE = new SpriteSourceType(CODEC);
    private static final FileToIdConverter CONVERTER = new FileToIdConverter("textures/aspects", ".png");
    private static final int CANVAS = 64;
    private static final int ICON = 16;

    @Override
    public void run(@NonNull ResourceManager manager, @NonNull Output output) {
        for (Map.Entry<ResourceLocation, Resource> entry : CONVERTER.listMatchingResources(manager).entrySet()) {
            ResourceLocation file = entry.getKey();
            ResourceLocation id = CONVERTER.fileToId(file);
            String path = id.getPath();
            String tag = path.substring(path.lastIndexOf('/') + 1);
            if (tag.startsWith("_")) {
                continue;
            }
            Resource original = entry.getValue();
            byte[] png;
            try (InputStream in = original.open()) {
                BufferedImage src = ImageIO.read(in);
                if (src == null) {
                    output.add(AspectBannerPatterns.spriteId(tag), original);
                    continue;
                }
                BufferedImage canvas = new BufferedImage(CANVAS, CANVAS, BufferedImage.TYPE_INT_ARGB);
                Graphics2D g = canvas.createGraphics();
                g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
                g.drawImage(src, (22 - ICON) / 2, (40 - ICON) / 2, ICON, ICON, null);
                g.drawImage(src, 22 + (20 - ICON) / 2, (40 - ICON) / 2, ICON, ICON, null);
                g.dispose();
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                ImageIO.write(canvas, "png", baos);
                png = baos.toByteArray();
            } catch (IOException e) {
                throw new RuntimeException("Failed to scale aspect texture " + id, e);
            }
            byte[] bytes = png;
            output.add(AspectBannerPatterns.spriteId(tag),
                    new Resource(original.source(), () -> new ByteArrayInputStream(bytes)));
        }
    }

    @Override
    public @NonNull SpriteSourceType type() {
        return TYPE;
    }
}
