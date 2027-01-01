package de.hysky.skyblocker.skyblock.dwarven.profittrackers.corpse;

import java.time.Instant;
import java.util.List;
import java.util.OptionalDouble;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import de.hysky.skyblocker.skyblock.dwarven.CorpseType;
import de.hysky.skyblocker.utils.ItemUtils;

public final class CorpseLoot {
	public static final Codec<CorpseLoot> CODEC = RecordCodecBuilder.create(instance -> instance.group(
			CorpseType.CODEC.fieldOf("corpseType").forGetter(CorpseLoot::corpseType),
			Reward.CODEC.listOf().fieldOf("rewards").forGetter(CorpseLoot::rewards),
			Codec.LONG.xmap(Instant::ofEpochMilli, Instant::toEpochMilli).fieldOf("timestamp").forGetter(CorpseLoot::timestamp),
			Codec.DOUBLE.fieldOf("profit").forGetter(CorpseLoot::profit),
			Codec.BOOL.optionalFieldOf("keySaved", false).forGetter(CorpseLoot::keySaved)
	).apply(instance, CorpseLoot::new));
	public static final Logger LOGGER = LoggerFactory.getLogger(CorpseLoot.class);

	private final CorpseType corpseType;
	private final List<Reward> rewards;
	private final Instant timestamp;
	private double profit;
	private final boolean keySaved;
	private boolean isPriceDataComplete = true;

	CorpseLoot(CorpseType corpseType, List<Reward> rewards, Instant timestamp, double profit, boolean keySaved) {
		this.corpseType = corpseType;
		this.rewards = rewards;
		this.timestamp = timestamp;
		this.profit = profit;
		this.keySaved = keySaved;
	}

	CorpseLoot(CorpseType corpseType, List<Reward> rewards, Instant timestamp, boolean keySaved) {
		this(corpseType, rewards, timestamp, 0, keySaved);
	}

	public CorpseType corpseType() { return corpseType; }

	public List<Reward> rewards() { return rewards; }

	public Instant timestamp() { return timestamp; }

	public boolean keySaved() { return keySaved; }

	public double keyPrice() { return keySaved ? 0 : corpseType.getKeyPrice(); }

	public double profit() { return profit; }

	public void profit(double profit) { this.profit = profit; }

	public void addLoot(String itemName, int amount) {
		String itemId = getItemId(itemName);
		if (itemId.isEmpty()) {
			LOGGER.error("No matching item id for name `{}`. Report this!", itemName);
			return;
		}
		Reward reward = new Reward(amount, itemId);
		rewards.add(reward);
		if (CorpseProfitTracker.PRICELESS_ITEMS.contains(itemId)) return;

		OptionalDouble price = ItemUtils.getItemPrice(itemId);
		if (price.isEmpty()) {
			LOGGER.warn("No price found for item `{}`.", itemId);
			// Only fired once per corpse
			if (isPriceDataComplete) LOGGER.warn("Profit calculation will not be accurate due to missing item price, therefore it will not be sent to chat. It will still be added to the corpse history.");
			markPriceDataIncomplete();
			return;
		}
		profit += price.getAsDouble() * amount;
		reward.pricePerUnit(price.getAsDouble());
	}

	public boolean isPriceDataComplete() { return isPriceDataComplete; }

	public void markPriceDataIncomplete() { isPriceDataComplete = false; }

	public void markPriceDataComplete() { isPriceDataComplete = true; }

	private static String getItemId(String itemName) {
		return CorpseProfitTracker.getName2IdMap().getOrDefault(itemName, "");
	}
}
