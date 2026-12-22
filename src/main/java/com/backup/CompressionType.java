package com.backup;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.StringRepresentable;
import org.jspecify.annotations.NonNull;

public enum CompressionType implements StringRepresentable {
    NONE(false),
    ZIP(false),
    GZIP(false),
    LZ4(false),
    XZ(true),
    LZMA(true);

    CompressionType(boolean slow){
        this.slow=slow;
    }
    private final boolean slow;

    public boolean slow(){
        return slow;
    }

    @Override
    public @NonNull String getSerializedName() {
        return this.toString();
    }

    public static final EnumCodec<CompressionType> CODEC = StringRepresentable.fromEnum(CompressionType::values);

    public static final StreamCodec<ByteBuf, CompressionType> PacketCodec = ByteBufCodecs.enumCodec(CompressionType.class,CompressionType::ordinal, ByIdMap.OutOfBoundsStrategy.CLAMP);


    public static CompressionType of(String type){
        for(CompressionType value : values()){
            if(value.toString().equalsIgnoreCase(type)){
                return value;

            }
        }
        return null;
    }
}
