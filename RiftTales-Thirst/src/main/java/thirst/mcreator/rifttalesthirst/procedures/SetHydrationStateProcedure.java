package thirst.mcreator.rifttalesthirst.procedures;

import thirst.mcreator.rifttalesthirst.network.RifttalesThirstModVariables;

import net.minecraft.world.entity.Entity;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.CommandSourceStack;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.arguments.DoubleArgumentType;

public class SetHydrationStateProcedure {
	public static void execute(CommandContext<CommandSourceStack> arguments) {
		{
			var _playerVars = (commandParameterEntity(arguments, "Player")).getCapability(RifttalesThirstModVariables.PLAYER_VARIABLES).orElse(null);
			if (_playerVars != null) {
				_playerVars.Hydration = DoubleArgumentType.getDouble(arguments, "Amount");
				_playerVars.markSyncDirty();
			}
		}
	}

	private static Entity commandParameterEntity(CommandContext<CommandSourceStack> arguments, String parameter) {
		try {
			return EntityArgument.getEntity(arguments, parameter);
		} catch (CommandSyntaxException e) {
			e.printStackTrace();
			return null;
		}
	}
}