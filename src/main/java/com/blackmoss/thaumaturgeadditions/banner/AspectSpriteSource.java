package com.blackmoss.thaumaturgeadditions.banner;

import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.renderer.texture.atlas.SpriteSource;
import net.minecraft.resources.FileToIdConverter;
import net.minecraft.resources.Identifier;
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
    public static final Identifier ID = ThaumaturgeAdditions.id("aspect_sprites");
    public static final MapCodec<AspectSpriteSource> CODEC = MapCodec.unit(new AspectSpriteSource());
    private static final FileToIdConverter CONVERTER = new FileToIdConverter("textures/aspects", ".png");
    private static final int CANVAS = 64;
    private static final int ICON = 16;
    private static final int SHIELD_ICON = 8;

    private static byte[] buildCanvas(BufferedImage src, int[][] draws) throws IOException {
        BufferedImage canvas = new BufferedImage(CANVAS, CANVAS, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = canvas.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
        for (int[] d : draws) {
            g.drawImage(src, d[0], d[1], d[2], d[3], null);
        }
        g.dispose();
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(canvas, "png", baos);
        return baos.toByteArray();
    }

    @Override
    public void run(@NonNull ResourceManager manager, @NonNull Output output) {
        for (Map.Entry<Identifier, Resource> entry : CONVERTER.listMatchingResources(manager).entrySet()) {
            Identifier id = entry.getKey();
            Resource original = entry.getValue();
            byte[] bannerPng;
            byte[] shieldPng;
            try (InputStream in = original.open()) {
                BufferedImage src = ImageIO.read(in);
                if (src == null) {
                    output.add(id, original);
                    output.add(AspectBannerPatterns.shieldSpriteId(id), original);
                    continue;
                }
                bannerPng = buildCanvas(src, new int[][]{
                        {(22 - ICON) / 2, (40 - ICON) / 2, ICON, ICON},
                        {22 + (20 - ICON) / 2, (40 - ICON) / 2, ICON, ICON}
                });
                shieldPng = buildCanvas(src, new int[][]{
                        {3, 8, SHIELD_ICON, SHIELD_ICON}
                });
            } catch (IOException e) {
                throw new RuntimeException("Failed to scale aspect texture " + id, e);
            }
            byte[] banner = bannerPng;
            byte[] shield = shieldPng;
            output.add(id, new Resource(original.source(), () -> new ByteArrayInputStream(banner)));
            output.add(AspectBannerPatterns.shieldSpriteId(id),
                    new Resource(original.source(), () -> new ByteArrayInputStream(shield)));
        }
    }

    @Override
    public @NonNull MapCodec<? extends SpriteSource> codec() {
        return CODEC;
    }
}
