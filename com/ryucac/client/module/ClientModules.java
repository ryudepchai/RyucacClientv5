package com.ryucac.client.module;

import java.util.ArrayList;
import java.util.List;

/** Registry of Ryucac modules and a clean-room Meteor module-name catalog. */
public final class ClientModules {
    public static final Module COORDINATES = new Module("Coordinates", "Show current XYZ", Category.HUD, true);
    public static final Module FPS = new Module("FPS", "Show frames per second", Category.HUD, true);
    public static final Module PING = new Module("Ping", "Show connection latency", Category.HUD, false);
    public static final Module DIRECTION = new Module("Direction", "Show the direction you face", Category.HUD, false);
    public static final Module WATERMARK = new Module("Watermark", "Show the client name", Category.CLIENT, true);
    public static final Module ARRAY_LIST = new Module("ArrayList", "List enabled modules on screen", Category.CLIENT, true);
    public static final Module ANCHORAURA = new Module("AnchorAura", "Meteor module catalog entry: AnchorAura. Implementation not ported.", Category.COMBAT, false);
    public static final Module ANTIANCHOR = new Module("AntiAnchor", "Meteor module catalog entry: AntiAnchor. Implementation not ported.", Category.COMBAT, false);
    public static final Module ANTIANVIL = new Module("AntiAnvil", "Meteor module catalog entry: AntiAnvil. Implementation not ported.", Category.COMBAT, false);
    public static final Module ANTIBED = new Module("AntiBed", "Meteor module catalog entry: AntiBed. Implementation not ported.", Category.COMBAT, false);
    public static final Module ARROWDODGE = new Module("ArrowDodge", "Meteor module catalog entry: ArrowDodge. Implementation not ported.", Category.COMBAT, false);
    public static final Module ATTRIBUTESWAP = new Module("AttributeSwap", "Meteor module catalog entry: AttributeSwap. Implementation not ported.", Category.COMBAT, false);
    public static final Module AUTOANVIL = new Module("AutoAnvil", "Meteor module catalog entry: AutoAnvil. Implementation not ported.", Category.COMBAT, false);
    public static final Module AUTOARMOR = new Module("AutoArmor", "Meteor module catalog entry: AutoArmor. Implementation not ported.", Category.COMBAT, false);
    public static final Module AUTOCITY = new Module("AutoCity", "Meteor module catalog entry: AutoCity. Implementation not ported.", Category.COMBAT, false);
    public static final Module AUTOEXP = new Module("AutoEXP", "Meteor module catalog entry: AutoEXP. Implementation not ported.", Category.COMBAT, false);
    public static final Module AUTOLOG = new Module("AutoLog", "Meteor module catalog entry: AutoLog. Implementation not ported.", Category.COMBAT, false);
    public static final Module AUTOTOTEM = new Module("AutoTotem", "Meteor module catalog entry: AutoTotem. Implementation not ported.", Category.COMBAT, false);
    public static final Module AUTOTRAP = new Module("AutoTrap", "Meteor module catalog entry: AutoTrap. Implementation not ported.", Category.COMBAT, false);
    public static final Module AUTOWEAPON = new Module("AutoWeapon", "Meteor module catalog entry: AutoWeapon. Implementation not ported.", Category.COMBAT, false);
    public static final Module AUTOWEB = new Module("AutoWeb", "Meteor module catalog entry: AutoWeb. Implementation not ported.", Category.COMBAT, false);
    public static final Module BEDAURA = new Module("BedAura", "Meteor module catalog entry: BedAura. Implementation not ported.", Category.COMBAT, false);
    public static final Module BOWAIMBOT = new Module("BowAimbot", "Meteor module catalog entry: BowAimbot. Implementation not ported.", Category.COMBAT, false);
    public static final Module BOWSPAM = new Module("BowSpam", "Meteor module catalog entry: BowSpam. Implementation not ported.", Category.COMBAT, false);
    public static final Module BURROW = new Module("Burrow", "Meteor module catalog entry: Burrow. Implementation not ported.", Category.COMBAT, false);
    public static final Module CRITICALS = new Module("Criticals", "Meteor module catalog entry: Criticals. Implementation not ported.", Category.COMBAT, false);
    public static final Module CRYSTALAURA = new Module("CrystalAura", "Meteor module catalog entry: CrystalAura. Implementation not ported.", Category.COMBAT, false);
    public static final Module HITBOXES = new Module("Hitboxes", "Meteor module catalog entry: Hitboxes. Implementation not ported.", Category.COMBAT, false);
    public static final Module HOLEFILLER = new Module("HoleFiller", "Meteor module catalog entry: HoleFiller. Implementation not ported.", Category.COMBAT, false);
    public static final Module KILLAURA = new Module("KillAura", "Meteor module catalog entry: KillAura. Implementation not ported.", Category.COMBAT, false);
    public static final Module OFFHAND = new Module("Offhand", "Meteor module catalog entry: Offhand. Implementation not ported.", Category.COMBAT, false);
    public static final Module QUIVER = new Module("Quiver", "Meteor module catalog entry: Quiver. Implementation not ported.", Category.COMBAT, false);
    public static final Module SELFANVIL = new Module("SelfAnvil", "Meteor module catalog entry: SelfAnvil. Implementation not ported.", Category.COMBAT, false);
    public static final Module SELFTRAP = new Module("SelfTrap", "Meteor module catalog entry: SelfTrap. Implementation not ported.", Category.COMBAT, false);
    public static final Module SELFWEB = new Module("SelfWeb", "Meteor module catalog entry: SelfWeb. Implementation not ported.", Category.COMBAT, false);
    public static final Module SURROUND = new Module("Surround", "Meteor module catalog entry: Surround. Implementation not ported.", Category.COMBAT, false);
    public static final Module ANTIPACKETKICK = new Module("AntiPacketKick", "Meteor module catalog entry: AntiPacketKick. Implementation not ported.", Category.MISC, false);
    public static final Module AUTORECONNECT = new Module("AutoReconnect", "Meteor module catalog entry: AutoReconnect. Implementation not ported.", Category.MISC, false);
    public static final Module BETTERBEACONS = new Module("BetterBeacons", "Meteor module catalog entry: BetterBeacons. Implementation not ported.", Category.MISC, false);
    public static final Module BETTERCHAT = new Module("BetterChat", "Meteor module catalog entry: BetterChat. Implementation not ported.", Category.MISC, false);
    public static final Module BOOKBOT = new Module("BookBot", "Meteor module catalog entry: BookBot. Implementation not ported.", Category.MISC, false);
    public static final Module DISCORDPRESENCE = new Module("DiscordPresence", "Meteor module catalog entry: DiscordPresence. Implementation not ported.", Category.MISC, false);
    public static final Module INVENTORYTWEAKS = new Module("InventoryTweaks", "Meteor module catalog entry: InventoryTweaks. Implementation not ported.", Category.MISC, false);
    public static final Module MESSAGEAURA = new Module("MessageAura", "Meteor module catalog entry: MessageAura. Implementation not ported.", Category.MISC, false);
    public static final Module NOTEBOT = new Module("Notebot", "Meteor module catalog entry: Notebot. Implementation not ported.", Category.MISC, false);
    public static final Module NOTIFIER = new Module("Notifier", "Meteor module catalog entry: Notifier. Implementation not ported.", Category.MISC, false);
    public static final Module PACKETCANCELLER = new Module("PacketCanceller", "Meteor module catalog entry: PacketCanceller. Implementation not ported.", Category.MISC, false);
    public static final Module PACKETLOGGER = new Module("PacketLogger", "Meteor module catalog entry: PacketLogger. Implementation not ported.", Category.MISC, false);
    public static final Module SERVERSPOOF = new Module("ServerSpoof", "Meteor module catalog entry: ServerSpoof. Implementation not ported.", Category.MISC, false);
    public static final Module SOUNDBLOCKER = new Module("SoundBlocker", "Meteor module catalog entry: SoundBlocker. Implementation not ported.", Category.MISC, false);
    public static final Module SPAM = new Module("Spam", "Meteor module catalog entry: Spam. Implementation not ported.", Category.MISC, false);
    public static final Module AIRJUMP = new Module("AirJump", "Meteor module catalog entry: AirJump. Implementation not ported.", Category.MOVEMENT, false);
    public static final Module ANCHOR = new Module("Anchor", "Meteor module catalog entry: Anchor. Implementation not ported.", Category.MOVEMENT, false);
    public static final Module ANTIVOID = new Module("AntiVoid", "Meteor module catalog entry: AntiVoid. Implementation not ported.", Category.MOVEMENT, false);
    public static final Module AUTOJUMP = new Module("AutoJump", "Meteor module catalog entry: AutoJump. Implementation not ported.", Category.MOVEMENT, false);
    public static final Module AUTOWALK = new Module("AutoWalk", "Meteor module catalog entry: AutoWalk. Implementation not ported.", Category.MOVEMENT, false);
    public static final Module AUTOWASP = new Module("AutoWasp", "Meteor module catalog entry: AutoWasp. Implementation not ported.", Category.MOVEMENT, false);
    public static final Module BLINK = new Module("Blink", "Meteor module catalog entry: Blink. Implementation not ported.", Category.MOVEMENT, false);
    public static final Module CLICKTP = new Module("ClickTP", "Meteor module catalog entry: ClickTP. Implementation not ported.", Category.MOVEMENT, false);
    public static final Module ELYTRABOOST = new Module("ElytraBoost", "Meteor module catalog entry: ElytraBoost. Implementation not ported.", Category.MOVEMENT, false);
    public static final Module ENTITYCONTROL = new Module("EntityControl", "Meteor module catalog entry: EntityControl. Implementation not ported.", Category.MOVEMENT, false);
    public static final Module FASTCLIMB = new Module("FastClimb", "Meteor module catalog entry: FastClimb. Implementation not ported.", Category.MOVEMENT, false);
    public static final Module FLIGHT = new Module("Flight", "Meteor module catalog entry: Flight. Implementation not ported.", Category.MOVEMENT, false);
    public static final Module GUIMOVE = new Module("GUIMove", "Meteor module catalog entry: GUIMove. Implementation not ported.", Category.MOVEMENT, false);
    public static final Module HIGHJUMP = new Module("HighJump", "Meteor module catalog entry: HighJump. Implementation not ported.", Category.MOVEMENT, false);
    public static final Module JESUS = new Module("Jesus", "Meteor module catalog entry: Jesus. Implementation not ported.", Category.MOVEMENT, false);
    public static final Module LONGJUMP = new Module("LongJump", "Meteor module catalog entry: LongJump. Implementation not ported.", Category.MOVEMENT, false);
    public static final Module NOFALL = new Module("NoFall", "Meteor module catalog entry: NoFall. Implementation not ported.", Category.MOVEMENT, false);
    public static final Module NOSLOW = new Module("NoSlow", "Meteor module catalog entry: NoSlow. Implementation not ported.", Category.MOVEMENT, false);
    public static final Module PARKOUR = new Module("Parkour", "Meteor module catalog entry: Parkour. Implementation not ported.", Category.MOVEMENT, false);
    public static final Module REVERSESTEP = new Module("ReverseStep", "Meteor module catalog entry: ReverseStep. Implementation not ported.", Category.MOVEMENT, false);
    public static final Module SAFEWALK = new Module("SafeWalk", "Meteor module catalog entry: SafeWalk. Implementation not ported.", Category.MOVEMENT, false);
    public static final Module SCAFFOLD = new Module("Scaffold", "Meteor module catalog entry: Scaffold. Implementation not ported.", Category.MOVEMENT, false);
    public static final Module SLIPPY = new Module("Slippy", "Meteor module catalog entry: Slippy. Implementation not ported.", Category.MOVEMENT, false);
    public static final Module SNEAK = new Module("Sneak", "Meteor module catalog entry: Sneak. Implementation not ported.", Category.MOVEMENT, false);
    public static final Module SPIDER = new Module("Spider", "Meteor module catalog entry: Spider. Implementation not ported.", Category.MOVEMENT, false);
    public static final Module SPRINT = new Module("Sprint", "Meteor module catalog entry: Sprint. Implementation not ported.", Category.MOVEMENT, false);
    public static final Module STEP = new Module("Step", "Meteor module catalog entry: Step. Implementation not ported.", Category.MOVEMENT, false);
    public static final Module TRIDENTBOOST = new Module("TridentBoost", "Meteor module catalog entry: TridentBoost. Implementation not ported.", Category.MOVEMENT, false);
    public static final Module VELOCITY = new Module("Velocity", "Meteor module catalog entry: Velocity. Implementation not ported.", Category.MOVEMENT, false);
    public static final Module AIRPLACE = new Module("AirPlace", "Meteor module catalog entry: AirPlace. Implementation not ported.", Category.PLAYER, false);
    public static final Module ANTIAFK = new Module("AntiAFK", "Meteor module catalog entry: AntiAFK. Implementation not ported.", Category.PLAYER, false);
    public static final Module ANTIHUNGER = new Module("AntiHunger", "Meteor module catalog entry: AntiHunger. Implementation not ported.", Category.PLAYER, false);
    public static final Module AUTOCLICKER = new Module("AutoClicker", "Meteor module catalog entry: AutoClicker. Implementation not ported.", Category.PLAYER, false);
    public static final Module AUTOEAT = new Module("AutoEat", "Meteor module catalog entry: AutoEat. Implementation not ported.", Category.PLAYER, false);
    public static final Module AUTOFISH = new Module("AutoFish", "Meteor module catalog entry: AutoFish. Implementation not ported.", Category.PLAYER, false);
    public static final Module AUTOGAP = new Module("AutoGap", "Meteor module catalog entry: AutoGap. Implementation not ported.", Category.PLAYER, false);
    public static final Module AUTOMEND = new Module("AutoMend", "Meteor module catalog entry: AutoMend. Implementation not ported.", Category.PLAYER, false);
    public static final Module AUTOREPLENISH = new Module("AutoReplenish", "Meteor module catalog entry: AutoReplenish. Implementation not ported.", Category.PLAYER, false);
    public static final Module AUTORESPAWN = new Module("AutoRespawn", "Meteor module catalog entry: AutoRespawn. Implementation not ported.", Category.PLAYER, false);
    public static final Module AUTOTOOL = new Module("AutoTool", "Meteor module catalog entry: AutoTool. Implementation not ported.", Category.PLAYER, false);
    public static final Module BREAKDELAY = new Module("BreakDelay", "Meteor module catalog entry: BreakDelay. Implementation not ported.", Category.PLAYER, false);
    public static final Module CHESTSWAP = new Module("ChestSwap", "Meteor module catalog entry: ChestSwap. Implementation not ported.", Category.PLAYER, false);
    public static final Module EXPTHROWER = new Module("EXPThrower", "Meteor module catalog entry: EXPThrower. Implementation not ported.", Category.PLAYER, false);
    public static final Module FAKEPLAYER = new Module("FakePlayer", "Meteor module catalog entry: FakePlayer. Implementation not ported.", Category.PLAYER, false);
    public static final Module FASTUSE = new Module("FastUse", "Meteor module catalog entry: FastUse. Implementation not ported.", Category.PLAYER, false);
    public static final Module GHOSTHAND = new Module("GhostHand", "Meteor module catalog entry: GhostHand. Implementation not ported.", Category.PLAYER, false);
    public static final Module INSTANTREBREAK = new Module("InstantRebreak", "Meteor module catalog entry: InstantRebreak. Implementation not ported.", Category.PLAYER, false);
    public static final Module LIQUIDINTERACT = new Module("LiquidInteract", "Meteor module catalog entry: LiquidInteract. Implementation not ported.", Category.PLAYER, false);
    public static final Module MIDDLECLICKEXTRA = new Module("MiddleClickExtra", "Meteor module catalog entry: MiddleClickExtra. Implementation not ported.", Category.PLAYER, false);
    public static final Module MULTITASK = new Module("Multitask", "Meteor module catalog entry: Multitask. Implementation not ported.", Category.PLAYER, false);
    public static final Module NAMEPROTECT = new Module("NameProtect", "Meteor module catalog entry: NameProtect. Implementation not ported.", Category.PLAYER, false);
    public static final Module NOINTERACT = new Module("NoInteract", "Meteor module catalog entry: NoInteract. Implementation not ported.", Category.PLAYER, false);
    public static final Module NOMININGTRACE = new Module("NoMiningTrace", "Meteor module catalog entry: NoMiningTrace. Implementation not ported.", Category.PLAYER, false);
    public static final Module NOROTATE = new Module("NoRotate", "Meteor module catalog entry: NoRotate. Implementation not ported.", Category.PLAYER, false);
    public static final Module NOSTATUSEFFECTS = new Module("NoStatusEffects", "Meteor module catalog entry: NoStatusEffects. Implementation not ported.", Category.PLAYER, false);
    public static final Module OFFHANDCRASH = new Module("OffhandCrash", "Meteor module catalog entry: OffhandCrash. Implementation not ported.", Category.PLAYER, false);
    public static final Module PORTALS = new Module("Portals", "Meteor module catalog entry: Portals. Implementation not ported.", Category.PLAYER, false);
    public static final Module POTIONSAVER = new Module("PotionSaver", "Meteor module catalog entry: PotionSaver. Implementation not ported.", Category.PLAYER, false);
    public static final Module REACH = new Module("Reach", "Meteor module catalog entry: Reach. Implementation not ported.", Category.PLAYER, false);
    public static final Module ROTATION = new Module("Rotation", "Meteor module catalog entry: Rotation. Implementation not ported.", Category.PLAYER, false);
    public static final Module SPEEDMINE = new Module("SpeedMine", "Meteor module catalog entry: SpeedMine. Implementation not ported.", Category.PLAYER, false);
    public static final Module BETTERTAB = new Module("BetterTab", "Meteor module catalog entry: BetterTab. Implementation not ported.", Category.RENDER, false);
    public static final Module BETTERTOOLTIPS = new Module("BetterTooltips", "Meteor module catalog entry: BetterTooltips. Implementation not ported.", Category.RENDER, false);
    public static final Module BLOCKSELECTION = new Module("BlockSelection", "Meteor module catalog entry: BlockSelection. Implementation not ported.", Category.RENDER, false);
    public static final Module BLUR = new Module("Blur", "Meteor module catalog entry: Blur. Implementation not ported.", Category.RENDER, false);
    public static final Module BOSSSTACK = new Module("BossStack", "Meteor module catalog entry: BossStack. Implementation not ported.", Category.RENDER, false);
    public static final Module BREADCRUMBS = new Module("Breadcrumbs", "Meteor module catalog entry: Breadcrumbs. Implementation not ported.", Category.RENDER, false);
    public static final Module BREAKINDICATORS = new Module("BreakIndicators", "Meteor module catalog entry: BreakIndicators. Implementation not ported.", Category.RENDER, false);
    public static final Module CAMERATWEAKS = new Module("CameraTweaks", "Meteor module catalog entry: CameraTweaks. Implementation not ported.", Category.RENDER, false);
    public static final Module CHAMS = new Module("Chams", "Meteor module catalog entry: Chams. Implementation not ported.", Category.RENDER, false);
    public static final Module CITYESP = new Module("CityESP", "Meteor module catalog entry: CityESP. Implementation not ported.", Category.RENDER, false);
    public static final Module ESP = new Module("ESP", "Meteor module catalog entry: ESP. Implementation not ported.", Category.RENDER, false);
    public static final Module ENTITYOWNER = new Module("EntityOwner", "Meteor module catalog entry: EntityOwner. Implementation not ported.", Category.RENDER, false);
    public static final Module FREELOOK = new Module("FreeLook", "Meteor module catalog entry: FreeLook. Implementation not ported.", Category.RENDER, false);
    public static final Module FREECAM = new Module("Freecam", "Meteor module catalog entry: Freecam. Implementation not ported.", Category.RENDER, false);
    public static final Module FULLBRIGHT = new Module("Fullbright", "Meteor module catalog entry: Fullbright. Implementation not ported.", Category.RENDER, false);
    public static final Module HANDVIEW = new Module("HandView", "Meteor module catalog entry: HandView. Implementation not ported.", Category.RENDER, false);
    public static final Module HOLEESP = new Module("HoleESP", "Meteor module catalog entry: HoleESP. Implementation not ported.", Category.RENDER, false);
    public static final Module ITEMHIGHLIGHT = new Module("ItemHighlight", "Meteor module catalog entry: ItemHighlight. Implementation not ported.", Category.RENDER, false);
    public static final Module ITEMPHYSICS = new Module("ItemPhysics", "Meteor module catalog entry: ItemPhysics. Implementation not ported.", Category.RENDER, false);
    public static final Module LIGHTOVERLAY = new Module("LightOverlay", "Meteor module catalog entry: LightOverlay. Implementation not ported.", Category.RENDER, false);
    public static final Module LOGOUTSPOTS = new Module("LogoutSpots", "Meteor module catalog entry: LogoutSpots. Implementation not ported.", Category.RENDER, false);
    public static final Module NAMETAGS = new Module("Nametags", "Meteor module catalog entry: Nametags. Implementation not ported.", Category.RENDER, false);
    public static final Module NORENDER = new Module("NoRender", "Meteor module catalog entry: NoRender. Implementation not ported.", Category.RENDER, false);
    public static final Module POPCHAMS = new Module("PopChams", "Meteor module catalog entry: PopChams. Implementation not ported.", Category.RENDER, false);
    public static final Module STORAGEESP = new Module("StorageESP", "Meteor module catalog entry: StorageESP. Implementation not ported.", Category.RENDER, false);
    public static final Module TIMECHANGER = new Module("TimeChanger", "Meteor module catalog entry: TimeChanger. Implementation not ported.", Category.RENDER, false);
    public static final Module TRACERS = new Module("Tracers", "Meteor module catalog entry: Tracers. Implementation not ported.", Category.RENDER, false);
    public static final Module TRAIL = new Module("Trail", "Meteor module catalog entry: Trail. Implementation not ported.", Category.RENDER, false);
    public static final Module TRAJECTORIES = new Module("Trajectories", "Meteor module catalog entry: Trajectories. Implementation not ported.", Category.RENDER, false);
    public static final Module TUNNELESP = new Module("TunnelESP", "Meteor module catalog entry: TunnelESP. Implementation not ported.", Category.RENDER, false);
    public static final Module VOIDESP = new Module("VoidESP", "Meteor module catalog entry: VoidESP. Implementation not ported.", Category.RENDER, false);
    public static final Module WALLHACK = new Module("WallHack", "Meteor module catalog entry: WallHack. Implementation not ported.", Category.RENDER, false);
    public static final Module WAYPOINTSMODULE = new Module("Waypoints", "Meteor module catalog entry: Waypoints. Implementation not ported.", Category.RENDER, false);
    public static final Module XRAY = new Module("Xray", "Meteor module catalog entry: Xray. Implementation not ported.", Category.RENDER, false);
    public static final Module ZOOM = new Module("Zoom", "Meteor module catalog entry: Zoom. Implementation not ported.", Category.RENDER, false);
    public static final Module AMBIENCE = new Module("Ambience", "Meteor module catalog entry: Ambience. Implementation not ported.", Category.WORLD, false);
    public static final Module AUTOBREED = new Module("AutoBreed", "Meteor module catalog entry: AutoBreed. Implementation not ported.", Category.WORLD, false);
    public static final Module AUTOBREWER = new Module("AutoBrewer", "Meteor module catalog entry: AutoBrewer. Implementation not ported.", Category.WORLD, false);
    public static final Module AUTOMOUNT = new Module("AutoMount", "Meteor module catalog entry: AutoMount. Implementation not ported.", Category.WORLD, false);
    public static final Module AUTONAMETAG = new Module("AutoNametag", "Meteor module catalog entry: AutoNametag. Implementation not ported.", Category.WORLD, false);
    public static final Module AUTOSHEARER = new Module("AutoShearer", "Meteor module catalog entry: AutoShearer. Implementation not ported.", Category.WORLD, false);
    public static final Module AUTOSIGN = new Module("AutoSign", "Meteor module catalog entry: AutoSign. Implementation not ported.", Category.WORLD, false);
    public static final Module AUTOSMELTER = new Module("AutoSmelter", "Meteor module catalog entry: AutoSmelter. Implementation not ported.", Category.WORLD, false);
    public static final Module BUILDHEIGHT = new Module("BuildHeight", "Meteor module catalog entry: BuildHeight. Implementation not ported.", Category.WORLD, false);
    public static final Module COLLISIONS = new Module("Collisions", "Meteor module catalog entry: Collisions. Implementation not ported.", Category.WORLD, false);
    public static final Module ECHESTFARMER = new Module("EChestFarmer", "Meteor module catalog entry: EChestFarmer. Implementation not ported.", Category.WORLD, false);
    public static final Module ENDERMANLOOK = new Module("EndermanLook", "Meteor module catalog entry: EndermanLook. Implementation not ported.", Category.WORLD, false);
    public static final Module EXCAVATOR = new Module("Excavator", "Meteor module catalog entry: Excavator. Implementation not ported.", Category.WORLD, false);
    public static final Module FLAMETHROWER = new Module("Flamethrower", "Meteor module catalog entry: Flamethrower. Implementation not ported.", Category.WORLD, false);
    public static final Module HIGHWAYBUILDER = new Module("HighwayBuilder", "Meteor module catalog entry: HighwayBuilder. Implementation not ported.", Category.WORLD, false);
    public static final Module INFINITYMINER = new Module("InfinityMiner", "Meteor module catalog entry: InfinityMiner. Implementation not ported.", Category.WORLD, false);
    public static final Module LIQUIDFILLER = new Module("LiquidFiller", "Meteor module catalog entry: LiquidFiller. Implementation not ported.", Category.WORLD, false);
    public static final Module MOUNTBYPASS = new Module("MountBypass", "Meteor module catalog entry: MountBypass. Implementation not ported.", Category.WORLD, false);
    public static final Module NOGHOSTBLOCKS = new Module("NoGhostBlocks", "Meteor module catalog entry: NoGhostBlocks. Implementation not ported.", Category.WORLD, false);
    public static final Module NUKER = new Module("Nuker", "Meteor module catalog entry: Nuker. Implementation not ported.", Category.WORLD, false);
    public static final Module PACKETMINE = new Module("PacketMine", "Meteor module catalog entry: PacketMine. Implementation not ported.", Category.WORLD, false);
    public static final Module SPAWNPROOFER = new Module("SpawnProofer", "Meteor module catalog entry: SpawnProofer. Implementation not ported.", Category.WORLD, false);
    public static final Module STASHFINDER = new Module("StashFinder", "Meteor module catalog entry: StashFinder. Implementation not ported.", Category.WORLD, false);
    public static final Module TIMER = new Module("Timer", "Meteor module catalog entry: Timer. Implementation not ported.", Category.WORLD, false);
    public static final Module VEINMINER = new Module("VeinMiner", "Meteor module catalog entry: VeinMiner. Implementation not ported.", Category.WORLD, false);
    public static final Module CPS = new Module("CPS", "Show left and right clicks per second", Category.HUD, false);
    public static final Module KEYSTROKES = new Module("Keystrokes", "Show W A S D and jump key states", Category.HUD, false);
    public static final Module ARMOR_STATUS = new Module("Armor Status", "Planned: show equipped armor status", Category.HUD, false);
    public static final Module TOTEM_COUNTER = new Module("Totem Counter", "Planned: count totems in inventory", Category.HUD, false);
    public static final Module SPEED = new Module("Speed", "Planned: show player movement speed", Category.HUD, false);
    public static final Module BIOME = new Module("Biome", "Planned: show current biome", Category.HUD, false);
    public static final Module DURABILITY = new Module("Durability", "Planned: show held item durability", Category.HUD, false);
    public static final Module CLOCK = new Module("Clock", "Show the local system time", Category.HUD, false);


    // Thirty additional implemented local HUD / client diagnostics.
    public static final Module PITCH = new Module("Pitch", "Show vertical camera angle", Category.HUD, false);
    public static final Module CHUNK_COORDS = new Module("Chunk Coordinates", "Show current chunk X and Z", Category.HUD, false);
    public static final Module BLOCK_COORDS = new Module("Block Coordinates", "Show floored block position", Category.HUD, false);
    public static final Module HORIZONTAL_SPEED = new Module("Horizontal Speed", "Show horizontal movement speed", Category.HUD, false);
    public static final Module VERTICAL_SPEED = new Module("Vertical Speed", "Show vertical movement speed", Category.HUD, false);
    public static final Module TOTAL_SPEED = new Module("Total Speed", "Show three-dimensional movement speed", Category.HUD, false);
    public static final Module MOVEMENT_STATE = new Module("Movement State", "Show current movement input state", Category.HUD, false);
    public static final Module MOUSE_BUTTONS = new Module("Mouse Buttons", "Show left and right mouse button states", Category.HUD, false);
    public static final Module WINDOW_RESOLUTION = new Module("Window Resolution", "Show game window resolution", Category.HUD, false);
    public static final Module SCREEN_STATE = new Module("Screen State", "Show whether a game screen is open", Category.HUD, false);
    public static final Module SESSION_TIMER = new Module("Session Timer", "Show time since client initialization", Category.HUD, false);
    public static final Module DATE = new Module("Date", "Show local date", Category.HUD, false);
    public static final Module SERVER_INFO = new Module("Server Info", "Show singleplayer or multiplayer connection status", Category.HUD, false);
    public static final Module CONNECTION_STATUS = new Module("Connection Status", "Show current network connection state", Category.HUD, false);
    public static final Module FACING_DEGREES = new Module("Facing Degrees", "Show normalized yaw angle", Category.HUD, false);
    public static final Module JUMP_STATE = new Module("Jump State", "Show jump key state", Category.HUD, false);
    public static final Module SNEAK_STATE = new Module("Sneak State", "Show sneak key state", Category.HUD, false);
    public static final Module SPRINT_STATE = new Module("Sprint State", "Show sprint key state", Category.HUD, false);
    public static final Module FORWARD_INPUT = new Module("Forward Input", "Show forward and backward input", Category.HUD, false);
    public static final Module STRAFE_INPUT = new Module("Strafe Input", "Show left and right input", Category.HUD, false);
    public static final Module POSITION_DELTA = new Module("Position Delta", "Show movement since previous HUD update", Category.HUD, false);
    public static final Module CLOCK_12H = new Module("12 Hour Clock", "Show local time in 12-hour format", Category.HUD, false);
    public static final Module YAW = new Module("Yaw", "Show horizontal camera angle", Category.HUD, false);
    public static final Module DIRECTION_ARROW = new Module("Direction Arrow", "Show a compact compass direction", Category.HUD, false);
    public static final Module PLAYER_HEIGHT = new Module("Player Height", "Show player Y coordinate", Category.HUD, false);
    public static final Module X_COORDINATE = new Module("X Coordinate", "Show player X coordinate", Category.HUD, false);
    public static final Module Z_COORDINATE = new Module("Z Coordinate", "Show player Z coordinate", Category.HUD, false);
    public static final Module COORDINATE_FRACTION = new Module("Coordinate Fraction", "Show fractional XYZ position", Category.HUD, false);
    public static final Module WINDOW_FOCUS = new Module("Window Focus", "Show whether the game window is focused", Category.HUD, false);
    public static final Module INPUT_SUMMARY = new Module("Input Summary", "Show movement and jump key summary", Category.HUD, false);


    // Thirty additional read-only HUD diagnostics added in 0.5.0.
    public static final Module BLOCK_X = new Module("Block X", "Show floored block X coordinate", Category.HUD, false);
    public static final Module BLOCK_Y = new Module("Block Y", "Show floored block Y coordinate", Category.HUD, false);
    public static final Module BLOCK_Z = new Module("Block Z", "Show floored block Z coordinate", Category.HUD, false);
    public static final Module CHUNK_X = new Module("Chunk X", "Show current chunk X coordinate", Category.HUD, false);
    public static final Module CHUNK_Z = new Module("Chunk Z", "Show current chunk Z coordinate", Category.HUD, false);
    public static final Module REGION_X = new Module("Region X", "Show region-file X coordinate", Category.HUD, false);
    public static final Module REGION_Z = new Module("Region Z", "Show region-file Z coordinate", Category.HUD, false);
    public static final Module LOCAL_CHUNK_X = new Module("Local Chunk X", "Show X position inside the current chunk", Category.HUD, false);
    public static final Module LOCAL_CHUNK_Z = new Module("Local Chunk Z", "Show Z position inside the current chunk", Category.HUD, false);
    public static final Module YAW_CARDINAL = new Module("Yaw Cardinal", "Show nearest cardinal direction", Category.HUD, false);
    public static final Module PITCH_DIRECTION = new Module("Pitch Direction", "Show whether the camera points up or down", Category.HUD, false);
    public static final Module CAMERA_QUADRANT = new Module("Camera Quadrant", "Show the current yaw quadrant", Category.HUD, false);
    public static final Module ORIGIN_DISTANCE = new Module("Origin Distance", "Show horizontal distance from world origin", Category.HUD, false);
    public static final Module ORIGIN_DISTANCE_3D = new Module("3D Origin Distance", "Show distance from world origin in 3D", Category.HUD, false);
    public static final Module ALTITUDE_BAND = new Module("Altitude Band", "Show a coarse altitude band from Y", Category.HUD, false);
    public static final Module HEIGHT_ABOVE_ZERO = new Module("Height Above Zero", "Show vertical distance above Y zero", Category.HUD, false);
    public static final Module HEIGHT_BELOW_ZERO = new Module("Height Below Zero", "Show vertical distance below Y zero", Category.HUD, false);
    public static final Module DIAGONAL_INPUT = new Module("Diagonal Input", "Show whether two movement directions are pressed", Category.HUD, false);
    public static final Module FORWARD_BACK_INPUT = new Module("Forward / Back", "Show forward and backward key state", Category.HUD, false);
    public static final Module LEFT_RIGHT_INPUT = new Module("Left / Right", "Show left and right key state", Category.HUD, false);
    public static final Module FPS_FRAME_TIME = new Module("FPS Frame Time", "Estimate frame time from current FPS", Category.HUD, false);
    public static final Module FPS_STATUS = new Module("FPS Status", "Show a coarse frame-rate status", Category.HUD, false);
    public static final Module PING_STATUS = new Module("Ping Status", "Show a coarse connection-latency status", Category.HUD, false);
    public static final Module SESSION_MINUTES = new Module("Session Minutes", "Show elapsed session time in minutes", Category.HUD, false);
    public static final Module SESSION_HOURS = new Module("Session Hours", "Show elapsed session time in hours", Category.HUD, false);
    public static final Module SYSTEM_HOUR = new Module("System Hour", "Show the current local hour", Category.HUD, false);
    public static final Module SYSTEM_MINUTE = new Module("System Minute", "Show the current local minute", Category.HUD, false);
    public static final Module SYSTEM_SECOND = new Module("System Second", "Show the current local second", Category.HUD, false);
    public static final Module YAW_SIGN = new Module("Yaw Sign", "Show yaw sign and normalized angle", Category.HUD, false);
    public static final Module PITCH_SIGN = new Module("Pitch Sign", "Show pitch sign and angle", Category.HUD, false);
    public static final Module POSITION_SUMMARY = new Module("Position Summary", "Show a compact rounded position summary", Category.HUD, false);\n
    public static final List<Module> ALL = List.of(
            COORDINATES, FPS, PING, DIRECTION, WATERMARK,
            ARRAY_LIST, ANCHORAURA, ANTIANCHOR, ANTIANVIL, ANTIBED,
            ARROWDODGE, ATTRIBUTESWAP, AUTOANVIL, AUTOARMOR, AUTOCITY,
            AUTOEXP, AUTOLOG, AUTOTOTEM, AUTOTRAP, AUTOWEAPON,
            AUTOWEB, BEDAURA, BOWAIMBOT, BOWSPAM, BURROW,
            CRITICALS, CRYSTALAURA, HITBOXES, HOLEFILLER, KILLAURA,
            OFFHAND, QUIVER, SELFANVIL, SELFTRAP, SELFWEB,
            SURROUND, ANTIPACKETKICK, AUTORECONNECT, BETTERBEACONS, BETTERCHAT,
            BOOKBOT, DISCORDPRESENCE, INVENTORYTWEAKS, MESSAGEAURA, NOTEBOT,
            NOTIFIER, PACKETCANCELLER, PACKETLOGGER, SERVERSPOOF, SOUNDBLOCKER,
            SPAM, AIRJUMP, ANCHOR, ANTIVOID, AUTOJUMP,
            AUTOWALK, AUTOWASP, BLINK, CLICKTP, ELYTRABOOST,
            ENTITYCONTROL, FASTCLIMB, FLIGHT, GUIMOVE, HIGHJUMP,
            JESUS, LONGJUMP, NOFALL, NOSLOW, PARKOUR,
            REVERSESTEP, SAFEWALK, SCAFFOLD, SLIPPY, SNEAK,
            SPIDER, SPRINT, STEP, TRIDENTBOOST, VELOCITY,
            AIRPLACE, ANTIAFK, ANTIHUNGER, AUTOCLICKER, AUTOEAT,
            AUTOFISH, AUTOGAP, AUTOMEND, AUTOREPLENISH, AUTORESPAWN,
            AUTOTOOL, BREAKDELAY, CHESTSWAP, EXPTHROWER, FAKEPLAYER,
            FASTUSE, GHOSTHAND, INSTANTREBREAK, LIQUIDINTERACT, MIDDLECLICKEXTRA,
            MULTITASK, NAMEPROTECT, NOINTERACT, NOMININGTRACE, NOROTATE,
            NOSTATUSEFFECTS, OFFHANDCRASH, PORTALS, POTIONSAVER, REACH,
            ROTATION, SPEEDMINE, BETTERTAB, BETTERTOOLTIPS, BLOCKSELECTION,
            BLUR, BOSSSTACK, BREADCRUMBS, BREAKINDICATORS, CAMERATWEAKS,
            CHAMS, CITYESP, ESP, ENTITYOWNER, FREELOOK,
            FREECAM, FULLBRIGHT, HANDVIEW, HOLEESP, ITEMHIGHLIGHT,
            ITEMPHYSICS, LIGHTOVERLAY, LOGOUTSPOTS, NAMETAGS, NORENDER,
            POPCHAMS, STORAGEESP, TIMECHANGER, TRACERS, TRAIL,
            TRAJECTORIES, TUNNELESP, VOIDESP, WALLHACK, WAYPOINTSMODULE,
            XRAY, ZOOM, AMBIENCE, AUTOBREED, AUTOBREWER,
            AUTOMOUNT, AUTONAMETAG, AUTOSHEARER, AUTOSIGN, AUTOSMELTER,
            BUILDHEIGHT, COLLISIONS, ECHESTFARMER, ENDERMANLOOK, EXCAVATOR,
            FLAMETHROWER, HIGHWAYBUILDER, INFINITYMINER, LIQUIDFILLER, MOUNTBYPASS,
            NOGHOSTBLOCKS, NUKER, PACKETMINE, SPAWNPROOFER, STASHFINDER,
            TIMER, VEINMINER, CPS, KEYSTROKES, ARMOR_STATUS,
            TOTEM_COUNTER, SPEED, BIOME, SERVER_INFO, DURABILITY,
            CLOCK, PITCH, CHUNK_COORDS, BLOCK_COORDS, HORIZONTAL_SPEED,
            VERTICAL_SPEED, TOTAL_SPEED, MOVEMENT_STATE, MOUSE_BUTTONS, WINDOW_RESOLUTION,
            SCREEN_STATE, SESSION_TIMER, DATE, CONNECTION_STATUS,
            FACING_DEGREES, JUMP_STATE, SNEAK_STATE, SPRINT_STATE, FORWARD_INPUT,
            STRAFE_INPUT, POSITION_DELTA, CLOCK_12H, YAW, DIRECTION_ARROW,
            PLAYER_HEIGHT, X_COORDINATE, Z_COORDINATE, COORDINATE_FRACTION,
            WINDOW_FOCUS, INPUT_SUMMARY,
            BLOCK_X, BLOCK_Y, BLOCK_Z, CHUNK_X, CHUNK_Z, REGION_X, REGION_Z,
            LOCAL_CHUNK_X, LOCAL_CHUNK_Z, YAW_CARDINAL, PITCH_DIRECTION, CAMERA_QUADRANT,
            ORIGIN_DISTANCE, ORIGIN_DISTANCE_3D, ALTITUDE_BAND, HEIGHT_ABOVE_ZERO,
            HEIGHT_BELOW_ZERO, DIAGONAL_INPUT, FORWARD_BACK_INPUT, LEFT_RIGHT_INPUT,
            FPS_FRAME_TIME, FPS_STATUS, PING_STATUS, SESSION_MINUTES, SESSION_HOURS,
            SYSTEM_HOUR, SYSTEM_MINUTE, SYSTEM_SECOND, YAW_SIGN, PITCH_SIGN
    );

    private ClientModules() {}

    public static List<Module> inCategory(Category category) {
        List<Module> result = new ArrayList<>();
        for (Module module : ALL) {
            if (module.category() == category) result.add(module);
        }
        return result;
    }
}
