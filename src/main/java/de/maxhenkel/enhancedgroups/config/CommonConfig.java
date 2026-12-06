package de.maxhenkel.enhancedgroups.config;

import de.maxhenkel.configbuilder.ConfigBuilder;
import de.maxhenkel.configbuilder.entry.ConfigEntry;

public class CommonConfig {

    public final ConfigEntry<Double> defaultInstantGroupRange;
    public final ConfigEntry<String> instantGroupName;
    public final ConfigEntry<Boolean> groupSummary;
    public final ConfigEntry<ForcedGroupType> forceGroupType;

    public CommonConfig(ConfigBuilder builder) {
        defaultInstantGroupRange = builder
                .doubleEntry("default_instant_group_range", 128D, 1D, Double.MAX_VALUE)
                .comment("The default range for the /instantgroup command if no range was provided");
        instantGroupName = builder
                .stringEntry("instant_group_name", "Instant Group")
                .comment("The name of the instant group");
        groupSummary = builder
                .booleanEntry("group_summary", true)
                .comment("Determines if a summary of all groups should be shown when a player joins the server");
        forceGroupType = builder
                .enumEntry("force_group_type", ForcedGroupType.OFF)
                .comment(
                        "Forces all groups to be of the given type",
                        "OFF - No group type is forced",
                        "NORMAL - All groups are forced to be normal groups",
                        "OPEN - All groups are forced to be open groups",
                        "ISOLATED - All groups are forced to be isolated groups"
                );
    }

}
