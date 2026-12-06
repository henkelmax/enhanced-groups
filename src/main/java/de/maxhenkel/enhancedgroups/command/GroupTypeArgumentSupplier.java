package de.maxhenkel.enhancedgroups.command;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import de.maxhenkel.admiral.argumenttype.ArgumentTypeSupplier;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.arguments.StringArgument;
import net.minecraft.commands.suggestions.ServerOnlyCustomSuggestion;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.commands.suggestions.SuggestionProviders;

public class GroupTypeArgumentSupplier implements ArgumentTypeSupplier<CommandSourceStack, CommandBuildContext, String> {

    public static final ServerOnlyCustomSuggestion GROUP_TYPE_SUGGESTION_PROVIDER = (server, context, builder) -> {
        return SuggestionContext.suggest(new String[]{GroupTypeArgumentTypeSupplier.NORMAL, GroupTypeArgumentTypeSupplier.OPEN, GroupTypeArgumentTypeSupplier.ISOLATED}, builder);
    };

    @Override
    public ArgumentType<String> get() {
        return StringArgument.word();
    }

    @Override
    public SuggestionProvider<CommandSourceStack> getSuggestionProvider() {
        return SuggestionProviders.serverOnly(GROUP_TYPE_SUGGESTION_PROVIDER);
    }

}
