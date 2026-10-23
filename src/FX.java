public class FX extends GameObject {
   public static final int _BLEND_MIX = 0;
   public static final int _BLEND_ADD = 1;
   public static final int _BLEND_MUL = 2;
   public static final int _PARTICLE_QUAD = 1;
   public static final int _PARTICLE_MESH = 2;
   public static final int _PARTICLE_PIECE_MESH = 3;
   public static final Vector _GRAVITY = new Vector(0.0F, -9.8F, 0.0F);

   final native void Scale();

   final native void EmiterContinuous(int var1);

   final native void DurationDyn(String var1);

   final native void SeqDurationDyn(String var1);

   final native void TextureRepeat(double var1);

   final native void ExecuteFXTraceDyn(String var1);

   final native void DirectionDyn(String var1, String var2, String var3);

   final native void DirVariationDyn(String var1, String var2, String var3);

   final native void TailRepeat(double var1);

   final native void TailRepeatDyn(String var1);

   final native void ParticleTraceTraceEvery(int var1);

   final native void ParticleReflectionTraceEvery(int var1);

   final native void MeshPart(String var1);

   final native void Position();

   final native void RandomPosition();

   final native void ParticleReflectionSpeedAttenuation(float var1);

   final native void FlareRange(double var1, double var3);

   final native void ExecuteFX(String var1);

   final native void Speed(double var1);

   final native void EmiterParticleCount(int var1);

   final native void ParticleTrailLengthtenSpeed(float var1);

   final native void GlassUnfreezeSpeed(double var1);

   final native void TowardsToCamera(int var1);

   final native void Texture(String var1);

   final native void ParticleTrailTexture(String var1);

   final native void DepthTestDisable();

   final native void Expl();

   final native void Density(double var1);

   final native void ParticleVelocity(double var1);

   final native void ParticleRandomVelocity(double var1, double var3);

   final native void Particle(int var1);

   final native void Glass(String var1);

   final native void GlassRotationDelay(double var1);

   final native void FlareFade(double var1, double var3);

   final native void RandomRotationFactor(double var1, double var3);

   final native void EmiterLifeTime(double var1);

   final native void ParticleLifeTime(double var1);

   final native void BlindRenderLast(int var1);

   final native void Offset();

   final native void LightRangeDyn(String var1);

   final native void BlendModeDyn(String var1);

   final native void ExecuteFXDyn(String var1);

   final native void BoxScaleFactorDyn(String var1, String var2, String var3);

   final native void TowardsToCameraDyn(String var1);

   final native void vDyn(String var1);

   final native void vDyn(String var1, String var2);

   final native void vDyn(String var1, String var2, String var3);

   final native void vDyn(String var1, String var2, String var3, String var4);

   final native void DensityDyn(String var1);

   final native void SpeedDyn(String var1);

   final native void EmiterSizeDyn(String var1, String var2);

   final native void EmiterParticleCountDyn(String var1);

   final native void EmiterContinuousDyn(String var1);

   final native void Duration(double var1);

   final native void SeqDuration(double var1);

   final native void Direction(Vector var1);

   final native void DirVariation(Vector var1);

   final native void ParticleDirVariationDyn(String var1, String var2);

   final native void ParticleVelocityDyn(String var1);

   final native void Rain(String var1);

   final native void TraceProjected(String var1);

   final native void Blind(String var1);

   final native void ParticleForceDyn(String var1, String var2, String var3);

   final native void ParticleTraceLinkToObject(int var1);

   final native void ParticleTrailWidth(float var1);

   final native void GlassParticleMassDeviation(double var1);

   final native void LightColor();

   final native void v(double var1, double var3, double var5, double var7);

   final native void v(double var1);

   final native void v(double var1, double var3);

   final native void RandomAnimAlpha();

   final native void v(double var1, double var3, double var5);

   final native void RandomAnimRotation();

   final native void LensFlare(String var1);

   final native void GlassRotation(Vector var1, Vector var2);

   final native void EmiterSize(double var1, double var3);

   final native void FlareLensSize(double var1, double var3);

   final native void GlassGridVertexDeviation(double var1, double var3);

   final native void Mesh();

   final native void GlassParticleMass(double var1);

   final native void ParticleTrace(String var1);

   final native void MeshFile(String var1);

   final native void LightRange(double var1);

   final native void TraceClipped(String var1);

   final native void SymCoordsDyn(String var1);

   final native void RepeatDyn(String var1);

   final native void EmiterLifeTimeDyn(String var1);

   final native void ParticleLifeTimeDyn(String var1);

   final native void ParticleMassDyn(String var1);

   final native void ParticleTraceDyn(String var1);

   final native void ParticleForce(Vector var1);

   final native void ParticleTail();

   final native void MeshFileDyn(String var1);

   final native void Light();

   final native void RandomAnimPosition();

   final native void Rotation();

   final native void RandomRotation();

   final native void ParticleDirVariation(double var1, double var3);

   final native void Repeat(double var1);

   final native void FlareLensCount(int var1);

   final native void BlendMode(int var1);

   final native void BlindColor();

   final native void ParticleTrailBlendMode(int var1);

   final native void Alpha();

   final native void RandomAlpha();

   final native void RandomAnimSize();

   final native void GlassGridSize(int var1, int var2);

   final native void SymCoords(int var1);

   final native void ParticleSystem(String var1);

   final native void ParticleTrailLength(int var1);

   final native void MeshPieces(Vector var1);

   final native void Sequence(String var1);

   final native void Size();

   final native void RandomSize();

   final native void Delay(double var1);

   final native void ExecuteFXTrace(String var1);

   final native void GlassFallDelay(double var1);

   final native void BoxScaleFactor(Vector var1);

   final native void ParticleMass(double var1);

   final native void Trace(String var1);
}
