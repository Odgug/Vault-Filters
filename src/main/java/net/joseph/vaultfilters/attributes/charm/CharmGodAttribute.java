package net.joseph.vaultfilters.attributes.charm;

import iskallia.vault.gear.charm.CharmEffect;
import iskallia.vault.core.vault.influence.VaultGod;
import iskallia.vault.item.gear.CharmItem;
import iskallia.vault.item.gear.VaultCharmItem;
import net.joseph.vaultfilters.attributes.abstracts.StringAttribute;
import net.minecraft.world.item.ItemStack;

public class CharmGodAttribute extends StringAttribute {
    public CharmGodAttribute(String value) {
        super(value);
    }

    @Override
    public String getValue(ItemStack itemStack) {
        try
        {
            if (itemStack.getItem() instanceof VaultCharmItem) {
                return VaultCharmItem.getGod(itemStack).map(VaultGod::getName).orElse(null);
            }
            if (!CharmItem.isIdentified(itemStack)) {
                return null;
            }

            // Charm or its config entry can be missing if the server's charm config changed
            CharmEffect<?> charm = CharmItem.getCharm(itemStack).orElse(null);
            if (charm == null || charm.getCharmConfig() == null) {
                return null;
            }

            String tooltip = ((CharmEffect.Config) charm.getCharmConfig().getConfig()).getAttribute().getReader().getModifierName();
            if (tooltip.contains("Velara")) {
                return "Velara";
            } else if (tooltip.contains("Idona")) {
                return "Idona";
            } else if (tooltip.contains("Tenos")) {
                return "Tenos";
            } else if (tooltip.contains("Wendarr")) {
                return "Wendarr";
            }

            return null;
        }
        catch (LinkageError e)
        {
            return null;
        }

    }

    @Override
    public String getNBTKey() {
        return "charm_god";
    }
}