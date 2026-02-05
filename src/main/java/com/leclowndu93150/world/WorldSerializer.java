package com.leclowndu93150.world;

import com.leclowndu93150.material.Material;

import java.io.*;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public class WorldSerializer {
    private static final int MAGIC = 0x53414E44;
    private static final int VERSION = 2;

    public static void save(PixelWorld world, File file) throws IOException {
        try (DataOutputStream out = new DataOutputStream(
                new GZIPOutputStream(new FileOutputStream(file)))) {

            out.writeInt(MAGIC);
            out.writeInt(VERSION);
            out.writeInt(world.getWidth());
            out.writeInt(world.getHeight());

            byte[] materials = world.getMaterials();
            int[] colors = world.getColors();
            short[] lifetimes = world.getLifetimes();

            int i = 0;
            int size = materials.length;
            while (i < size) {
                byte mat = materials[i];
                int count = 1;

                while (i + count < size && materials[i + count] == mat && count < 65535) {
                    count++;
                }

                out.writeByte(mat);
                out.writeShort(count);

                for (int j = 0; j < count; j++) {
                    out.writeInt(colors[i + j]);
                    out.writeShort(lifetimes[i + j]);
                }

                i += count;
            }
        }
    }

    public static void load(PixelWorld world, File file) throws IOException {
        try (DataInputStream in = new DataInputStream(
                new GZIPInputStream(new FileInputStream(file)))) {

            int magic = in.readInt();
            if (magic != MAGIC) {
                throw new IOException("Invalid file format");
            }

            int version = in.readInt();
            int width = in.readInt();
            int height = in.readInt();

            if (width != world.getWidth() || height != world.getHeight()) {
                throw new IOException("World size mismatch");
            }

            world.clear();

            byte[] materials = world.getMaterials();
            int[] colors = world.getColors();
            short[] lifetimes = world.getLifetimes();
            int size = materials.length;
            int i = 0;

            if (version == 1) {
                while (i < size) {
                    int materialOrdinal = in.readUnsignedByte();
                    int count = in.readUnsignedShort();

                    for (int j = 0; j < count && i < size; j++, i++) {
                        world.setPixel(i % width, i / width, Material.values()[materialOrdinal]);
                    }
                }
            } else {
                while (i < size) {
                    byte mat = in.readByte();
                    int count = in.readUnsignedShort();

                    for (int j = 0; j < count && i < size; j++, i++) {
                        materials[i] = mat;
                        colors[i] = in.readInt();
                        lifetimes[i] = in.readShort();
                    }
                }
            }
        }
    }
}
