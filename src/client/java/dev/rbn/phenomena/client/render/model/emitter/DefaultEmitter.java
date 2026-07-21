package dev.rbn.phenomena.client.render.model.emitter;

import net.fabricmc.fabric.api.renderer.v1.mesh.*;
import net.fabricmc.fabric.api.util.TriState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.core.Direction;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class DefaultEmitter implements QuadEmitter {
    protected final QuadEmitter delegate;

    public DefaultEmitter(QuadEmitter delegate) {
        this.delegate = delegate;
    }

    @Override
    public @NonNull QuadEmitter pos(int vertexIndex, float x, float y, float z) {
        return delegate.pos(vertexIndex, x, y, z);
    }

    @Override
    public @NonNull QuadEmitter color(int vertexIndex, int color) {
        return delegate.color(vertexIndex, color);
    }

    @Override
    public @NonNull QuadEmitter uv(int vertexIndex, float u, float v) {
        return delegate.uv(vertexIndex, u, v);
    }

    @Override
    public @NonNull QuadEmitter lightmap(int vertexIndex, int lightmap) {
        return delegate.lightmap(vertexIndex, lightmap);
    }

    @Override
    public @NonNull QuadEmitter normal(int vertexIndex, float x, float y, float z) {
        return delegate.normal(vertexIndex, x, y, z);
    }

    @Override
    public @NonNull QuadEmitter nominalFace(@Nullable Direction face) {
        return delegate.nominalFace(face);
    }

    @Override
    public @NonNull QuadEmitter cullFace(@Nullable Direction face) {
        return delegate.cullFace(face);
    }

    @Override
    public @NonNull QuadEmitter renderLayer(@Nullable ChunkSectionLayer renderLayer) {
        return delegate.renderLayer(renderLayer);
    }

    @Override
    public @NonNull QuadEmitter emissive(boolean emissive) {
        return delegate.emissive(false);
    }

    @Override
    public @NonNull QuadEmitter diffuseShade(boolean shade) {
        return delegate.diffuseShade(true);
    }

    @Override
    public @NonNull QuadEmitter ambientOcclusion(@NonNull TriState ao) {
        return delegate.ambientOcclusion(TriState.FALSE);
    }

    @Override
    public @NonNull QuadEmitter glint(ItemStackRenderState.@Nullable FoilType foilType) {
        return delegate.glint(foilType);
    }

    @Override
    public @NonNull QuadEmitter shadeMode(@NonNull ShadeMode mode) {
        return delegate.shadeMode(mode);
    }

    @Override
    public @NonNull QuadEmitter atlas(@NonNull QuadAtlas quadAtlas) {
        return delegate.atlas(quadAtlas);
    }

    @Override
    public @NonNull QuadEmitter tintIndex(int tintIndex) {
        return delegate.tintIndex(tintIndex);
    }

    @Override
    public @NonNull QuadEmitter tag(int tag) {
        return delegate.tag(tag);
    }

    @Override
    public @NonNull QuadEmitter copyFrom(@NonNull QuadView quad) {
        return delegate.copyFrom(quad);
    }

    @Override
    public @NonNull QuadEmitter fromBakedQuad(@NonNull BakedQuad quad) {
        return delegate.fromBakedQuad(quad);
    }

    @Override
    public void pushTransform(@NonNull QuadTransform transform) {
        delegate.pushTransform(transform);
    }

    @Override
    public void popTransform() {
        delegate.popTransform();
    }

    @Override
    public @NonNull QuadEmitter emit() {
        return delegate.emit();
    }

    @Override
    public float x(int vertexIndex) {
        return delegate.x(vertexIndex);
    }

    @Override
    public float y(int vertexIndex) {
        return delegate.y(vertexIndex);
    }

    @Override
    public float z(int vertexIndex) {
        return delegate.z(vertexIndex);
    }

    @Override
    public float posByIndex(int vertexIndex, int coordinateIndex) {
        return delegate.posByIndex(vertexIndex, coordinateIndex);
    }

    @Override
    public @NonNull Vector3f copyPos(int vertexIndex, @Nullable Vector3f target) {
        return delegate.copyPos(vertexIndex, target);
    }

    @Override
    public int color(int vertexIndex) {
        return delegate.color(vertexIndex);
    }

    @Override
    public float u(int vertexIndex) {
        return delegate.u(vertexIndex);
    }

    @Override
    public float v(int vertexIndex) {
        return delegate.v(vertexIndex);
    }

    @Override
    public @NonNull Vector2f copyUv(int vertexIndex, @Nullable Vector2f target) {
        return delegate.copyUv(vertexIndex, target);
    }

    @Override
    public int lightmap(int vertexIndex) {
        return delegate.lightmap(vertexIndex);
    }

    @Override
    public boolean hasNormal(int vertexIndex) {
        return delegate.hasNormal(vertexIndex);
    }

    @Override
    public float normalX(int vertexIndex) {
        return delegate.normalX(vertexIndex);
    }

    @Override
    public float normalY(int vertexIndex) {
        return delegate.normalY(vertexIndex);
    }

    @Override
    public float normalZ(int vertexIndex) {
        return delegate.normalZ(vertexIndex);
    }

    @Override
    public @Nullable Vector3f copyNormal(int vertexIndex, @Nullable Vector3f target) {
        return delegate.copyNormal(vertexIndex, target);
    }

    @Override
    public @NonNull Vector3fc faceNormal() {
        return delegate.faceNormal();
    }

    @Override
    public @NonNull Direction lightFace() {
        return delegate.lightFace();
    }

    @Override
    public @Nullable Direction nominalFace() {
        return delegate.nominalFace();
    }

    @Override
    public @Nullable Direction cullFace() {
        return delegate.cullFace();
    }

    @Override
    public @Nullable ChunkSectionLayer renderLayer() {
        return delegate.renderLayer();
    }

    @Override
    public boolean emissive() {
        return delegate.emissive();
    }

    @Override
    public boolean diffuseShade() {
        return delegate.diffuseShade();
    }

    @Override
    public @NonNull TriState ambientOcclusion() {
        return delegate.ambientOcclusion();
    }

    @Override
    public ItemStackRenderState.@Nullable FoilType glint() {
        return delegate.glint();
    }

    @Override
    public @NonNull ShadeMode shadeMode() {
        return delegate.shadeMode();
    }

    @Override
    public @NonNull QuadAtlas atlas() {
        return delegate.atlas();
    }

    @Override
    public int tintIndex() {
        return delegate.tintIndex();
    }

    @Override
    public int tag() {
        return delegate.tag();
    }
}
