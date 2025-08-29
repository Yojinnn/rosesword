package camoweed.rosesword;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import turniplabs.halplibe.util.ClientStartEntrypoint;
import turniplabs.halplibe.util.ConfigHandler;
import turniplabs.halplibe.util.GameStartEntrypoint;
import turniplabs.halplibe.util.RecipeEntrypoint;
import java.util.Properties;


public class ModMain implements ModInitializer, RecipeEntrypoint, GameStartEntrypoint {
    public static final String MOD_ID = "rosesword";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static int FORTUNE_AMOUNT;
    public static int itemId;
    @Override
    public void onInitialize() {
		ModItems.initItems();
        LOGGER.info("Rosesword initialized.");
    }

	@Override
	public void onRecipesReady() {

	}

	@Override
	public void initNamespaces() {

	}

	@Override
	public void beforeGameStart() {

	}

	@Override
	public void afterGameStart() {

	}
    static {
        Properties prop = new Properties();
        prop.setProperty("starting_block_id", "6700");
        prop.setProperty("starting_item_id", "21400");
        prop.setProperty("gui_backpack_id", "20");
        prop.setProperty("fortune_amount", "3");
        prop.setProperty("looting_amount", "3");
        prop.setProperty("star_spawn_rate", "7500");
        ConfigHandler config = new ConfigHandler("roseword", prop);
        FORTUNE_AMOUNT = config.getInt("fortune_amount");
        config.updateConfig();




}}
