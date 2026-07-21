package dev.rbn.phenomena.client.render.model.emitter;

import net.fabricmc.fabric.api.renderer.v1.mesh.QuadEmitter;
import net.fabricmc.fabric.api.renderer.v1.mesh.QuadView;
import net.fabricmc.fabric.api.util.TriState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import org.joml.Vector3f;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class TopWarpingEmitter extends DefaultEmitter{
    private final BlockPos pos;

    public TopWarpingEmitter(QuadEmitter delegate, BlockPos pos) {
        super(delegate);
        this.pos = pos;
    }

    private final Vector3f[] warped = {
            new Vector3f(),
            new Vector3f(),
            new Vector3f(),
            new Vector3f()
    };

    @Override
    public @NonNull QuadEmitter pos(int vertexIndex, float x, float y, float z) {
        float wx = x;
        float wy = y;
        float wz = z;

        if (y > 0.5f) {
            float worldX = pos.getX() + x;
            float worldY = pos.getY() + y;
            float worldZ = pos.getZ() + z;

            wx += waveX(worldX, worldY, worldZ);
            wy += height(worldX, worldY, worldZ);
            wz += waveZ(worldX, worldY, worldZ);
        }

        warped[vertexIndex].set(wx, wy, wz);

        if (vertexIndex == 3) {
            updateNormal();
        }

        return super.pos(vertexIndex, wx, wy, wz);
    }

    private void updateNormal() {
        Vector3f a = new Vector3f(warped[1]).sub(warped[0]);
        Vector3f b = new Vector3f(warped[2]).sub(warped[0]);

        Vector3f normal = a.cross(b).normalize();

        for (int i = 0; i < 4; i++) {
            super.normal(i, normal.x, normal.y, normal.z);
        }
    }

    private static float height(float x, float y, float z) {
        float t = 0.2f;

        float n = (float)Math.sin(x * 2.5f + z * 3.2f + t) + (float)Math.sin(x * 1.7f - z * 6.3f + t * 13f) + (float)Math.sin(x * 7.3f + z * 2.1f - t * 8f);

        return n * 0.1f;
    }

    private static float waveX(float x, float y, float z) {
        float t = 0.5f;

        return (float)(Math.sin(y * 3.0f + z * 4.0f + t)) * 0.2f;
    }

    private static float waveZ(float x, float y, float z) {
        float t = 0.5f;

        return (float)(Math.cos(x * 4.0f + y * 2.0f + t)) * 0.2f;
    }

    @Override
    public @NonNull QuadEmitter copyFrom(@NonNull QuadView quad) {
        super.copyFrom(quad);
        return this;
    }

    @Override
    public @NonNull QuadEmitter cullFace(@Nullable Direction face) {
        return this;
    }

    @Override
    public @NonNull QuadEmitter fromBakedQuad(@NonNull BakedQuad quad) {
        super.fromBakedQuad(quad);

        ambientOcclusion(TriState.FALSE);

        for (int i = 0; i < 4; i++) {
            var p = quad.position(i);

            pos(i, p.x(), p.y(), p.z());
        }

        return this;
    }
}