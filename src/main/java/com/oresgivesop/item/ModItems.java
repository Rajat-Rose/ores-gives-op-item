private static Item tierPickaxe(String name, float miningSpeed, int durability) {
    Tool tool = new Tool(
            List.of(
                    Rule.minesAndDrops(
                            net.minecraft.core.HolderSet.empty(),
                            miningSpeed
                    )
            ),
            miningSpeed,
            1,
            true
    );

    Item.Properties properties = itemProperties(name)
            .durability(durability)
            .component(DataComponents.TOOL, tool);

    return register(name, new Item(properties));
}
