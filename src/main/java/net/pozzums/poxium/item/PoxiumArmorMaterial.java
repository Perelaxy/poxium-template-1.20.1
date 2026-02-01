// package net.pozzums.poxium.item;
//
// import net.minecraft.item.ArmorItem;
// import net.minecraft.item.ArmorMaterial;
// import net.minecraft.recipe.Ingredient;
// import net.minecraft.sound.SoundEvent;
// import net.minecraft.sound.SoundEvents;
//
// public class PoxiumArmorMaterial implements ArmorMaterial {
//
//     // public static final PoxiumArmorMaterial INSTANCE = new PoxiumArmorMaterial();
//
//     // Armor protection values for each piece (helmet, chestplate, leggings, boots)
//     // Diamond:  [3, 8, 6, 3]
//     // Netherite:[3, 8, 6, 3] + knockback resistance
//     // Poxium:   [2, 7, 5, 2]
//     // private static final int[] BASE_DURABILITY = {13, 15, 16, 11};
//     // private static final int[] PROTECTION_VALUES = {2, 7, 5, 2};
//
//     // @Override
//     // public int getDurability(ArmorItem.Type type) {
//     //     return BASE_DURABILITY[type.getEquipmentSlot().getEntitySlotId()] * 28;
//     // }
//
//     // @Override
//     // public int getProtection(ArmorItem.Type type) {
//     //     return PROTECTION_VALUES[type.getEquipmentSlot().getEntitySlotId()];
//     // }
//
//     // @Override
//     // public int getEnchantability() {
//     //     return 15;
//     // }
//
//     // @Override
//     // public SoundEvent getEquipSound() {
//     //     return SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE;
//     // }
//
//     // @Override
//     // public Ingredient getRepairIngredient() {
//     //     return Ingredient.EMPTY;
//     // }
//
//     // @Override
//     // public String getName() {
//     //     return "poxium";
//     // }
//
//     // @Override
//     // public float getToughness() {
//     //     return 2.0F;
//     // }
//
//     // @Override
//     // public float getKnockbackResistance() {
//     //     return 0.0F;
//     // }
// }
