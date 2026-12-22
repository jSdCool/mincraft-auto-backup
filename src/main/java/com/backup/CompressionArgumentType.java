package com.backup;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import net.minecraft.commands.arguments.SerializableArgument;
import net.minecraft.network.chat.Component;
import org.jspecify.annotations.NonNull;

public class CompressionArgumentType implements SerializableArgument.ContextFree<CompressionType> {

    public static final CompressionArgumentType INSTANCE = new CompressionArgumentType();
    public static final Type<CompressionArgumentType> TYPE =  SerializableArgument.singletonType(INSTANCE);

    @Override
    public @NonNull CompressionType parse(@NonNull StringReader reader) throws CommandSyntaxException {
        String typeString = reader.readUnquotedString();
        CompressionType type = CompressionType.of(typeString);
        if(type==null){
            throw new DynamicCommandExceptionType(str -> Component.literal((String) str)).createWithContext(reader, typeString);
        }
        return type;
    }

    @Override
    public @NonNull Type<? extends ContextFree<CompressionType>> type() {
        return TYPE;
    }
}
