package dev.flarelog.vstuff.content.physics.ships.nails;

import dev.flarelog.vstuff.VStuff;
import dev.flarelog.vstuff.content.ropes.Rope;
import net.minecraft.ChatFormatting;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

import static dev.flarelog.vstuff.content.physics.ships.nails.Nail.nails;

public class NailItem extends Item {


  public static HashMap<BlockPos,BlockPos> posMap= new HashMap<>();
  public static Direction coolDirection;
  public static BlockPos blockToBeNailedTo;
    public NailItem(Properties pProperties) { super(pProperties);}

    @Override
    public InteractionResult useOn(UseOnContext context) {
        BlockPos clickedPos = context.getClickedPos();
        coolDirection = context.getClickedFace();
        BlockPos nextPos = clickedPos.relative(coolDirection, 1);
        blockToBeNailedTo = clickedPos;
        Nail nail = Nail.grabThatNailOerThereSonny(clickedPos);

        if ( nail == null) {
             nail = Nail.newNail(0.0, coolDirection, clickedPos);
        }
        posMap.put(nextPos,clickedPos);

        if (Nail.grabThatNailOerThereSonny(clickedPos) != null && context.getPlayer().isShiftKeyDown()){
            if (nail.rotation + 7.5 > 360){nail.rotation = 0.0;}

            nail.rotation += 7.5;
         context.getPlayer().displayClientMessage(Component.literal("Rotation set to " + nail.rotation + " degrees").withStyle(ChatFormatting.GREEN), true);

        }
        return InteractionResult.PASS;
    }


    public Nail getNail(Integer id) {
        return nails.get(id);
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {

            public BlockEntityWithoutLevelRenderer getNailRender() {
                return new NailHeadRenderer();
            }
        });
    }
        }

