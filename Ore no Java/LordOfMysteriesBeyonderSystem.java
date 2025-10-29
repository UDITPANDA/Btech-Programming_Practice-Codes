import java.util.*;

public class LordOfMysteriesBeyonderSystem {
    
    // Enums for different system components
    enum Epoch {
        FIRST_EPOCH("First Epoch - Age of Creation"),
        SECOND_EPOCH("Second Epoch - Age of Darkness"),
        THIRD_EPOCH("Third Epoch - Age of Catastrophe"),
        FOURTH_EPOCH("Fourth Epoch - Age of Gods"),
        FIFTH_EPOCH("Fifth Epoch - Age of Iron and Steam");
        
        private final String description;
        Epoch(String description) { this.description = description; }
        public String getDescription() { return description; }
    }
    
    enum Church {
        EVERNIGHT_GODDESS("Church of the Evernight Goddess"),
        LORD_OF_STORMS("Church of the Lord of Storms"),
        ETERNAL_BLAZING_SUN("Church of the Eternal Blazing Sun"),
        EARTH_MOTHER("Church of the Earth Mother"),
        GOD_OF_KNOWLEDGE("Church of the God of Knowledge and Wisdom"),
        GOD_OF_STEAM("Church of the God of Steam and Machinery"),
        GOD_OF_COMBAT("Church of the God of Combat"),
        NONE("Independent/No Church Affiliation");
        
        private final String name;
        Church(String name) { this.name = name; }
        public String getName() { return name; }
    }
    
    enum Pathway {
        FOOL(0, "Fool", Arrays.asList("Seer", "Clown", "Magician", "Nimblewright Master", "Faceless", "Marionettist", "Bizarro Sorcerer", "Scholar of Yore", "Miracle Invoker", "Fool")),
        DOOR(1, "Door", Arrays.asList("Apprentice", "Trickmaster", "Astrologer", "Planeswalker", "Mystic Mage", "Door of Ten Thousand Doors", "Scholar of Yore", "Miracle Invoker", "Angel of Time", "Door")),
        ERROR(2, "Error", Arrays.asList("Fortune Teller", "Soothsayer", "Prophet", "Disaster Priest", "Doomsday Seer", "Hermit of Fate", "Chaos Walker", "Black Emperor", "Sequence 1", "Error")),
        TYRANT(3, "Tyrant", Arrays.asList("Sailor", "Folk of Rage", "Seafarer", "Wind-blessed", "Tyrant", "Thunder God", "Ocean Songster", "Sea King", "Weather Warlock", "Tyrant")),
        WHITE_TOWER(4, "White Tower", Arrays.asList("Reader", "Erudite Scholar", "Librarian", "Professor", "Mysticologist", "Lorekeeper", "Warlock", "Scientist", "Sage", "White Tower")),
        VISIONARY(5, "Visionary", Arrays.asList("Spectator", "Psychiatrist", "Psychoanalyst", "Hypnotist", "Psychologist", "Dreamwalker", "Nightmare", "Manipulator", "Author", "Visionary")),
        HANGED_MAN(6, "Hanged Man", Arrays.asList("Secrets Suppliant", "Mystery Pryer", "Melee Scholar", "Warrior", "Guardian", "Dawn Knight", "Consul of Death", "Angel of Imagination", "Prince of Abolition", "Hanged Man")),
        SUN(7, "Sun", Arrays.asList("Bard", "Enlightened", "Notary", "Priest of Light", "Solar High Priest", "Dawn Paladin", "Rector", "Angel of Imagination", "Prince of Abolition", "Sun")),
        WHEEL_OF_FORTUNE(8, "Wheel of Fortune", Arrays.asList("Monster", "Zombie", "Wraith", "Rampager", "Druid", "Shepherd", "Shaman King", "Demi-God of Mount", "Death Consul", "Wheel of Fortune")),
        HERMIT(9, "Hermit", Arrays.asList("Mystery Pryer", "Melee Scholar", "Warrior", "Demon Hunter", "Guardian", "Dawn Knight", "Consul of Death", "Angel of Imagination", "Prince of Abolition", "Hermit")),
        PARAGON(10, "Paragon", Arrays.asList("Savant", "Archaeologist", "Appraiser", "Machinery Hivemind", "Artisan", "Astrologer", "Inventor", "Scientist", "Sage", "Paragon")),
        ARBITRATOR(11, "Arbitrator", Arrays.asList("Arbiter", "Lawyer", "Barbarian", "Disciplinary Paladin", "Imperative Mage", "Judge of Order", "Prince of Order", "Hand of Order", "Viscount of Peace", "Arbitrator")),
        DEATH(12, "Death", Arrays.asList("Corpse Collector", "Gravedigger", "Spirit Medium", "Spirit Guide", "Gatekeeper", "Artificial Death", "Pale Emperor", "Underworld Emperor", "Death Consul", "Death")),
        TWILIGHT_GIANT(13, "Twilight Giant", Arrays.asList("Warrior", "Pugilist", "Weapon Master", "Dawn Paladin", "Guardian", "Demon Hunter", "Silver Knight", "Angel of Imagination", "Prince of Abolition", "Twilight Giant")),
        RED_PRIEST(14, "Red Priest", Arrays.asList("Hunter", "Provoker", "Pyromaniac", "Conspirator", "Reaper", "Iron-blooded Knight", "War Bishop", "Conqueror", "Red Priest", "Red Priest")),
        DEMONESS(15, "Demoness", Arrays.asList("Assassin", "Instigator", "Witch", "Pleasure Witch", "Despair", "Silent Disciple", "Demoness of Unaging", "Demoness of Disasters", "Demoness of Apocalypse", "Primordial Demoness")),
        BLACK_EMPEROR(16, "Black Emperor", Arrays.asList("Lawyer", "Barbarian", "Briber", "Corrupted Noble", "Black Emperor", "Prince of Order", "Hand of Order", "Viscount of Peace", "Duke of Entropy", "Black Emperor")),
        JUSTICIAR(17, "Justiciar", Arrays.asList("Arbiter", "Lawyer", "Barbarian", "Disciplinary Paladin", "Imperative Mage", "Judge of Order", "Prince of Order", "Hand of Order", "Viscount of Peace", "Justiciar")),
        MOTHER(18, "Mother", Arrays.asList("Planter", "Beast Tamer", "Harvest Priest", "Shaman", "Druid", "Moon Apostle", "Beauty Goddess", "Harvest Goddess", "Life School Dean", "Mother")),
        MOON(19, "Moon", Arrays.asList("Apothecary", "Beast Tamer", "Vampire", "Potions Professor", "Werewolf", "Potions Professor", "Beauty Goddess", "Harvest Goddess", "Life School Dean", "Moon"));
        
        private final int id;
        private final String name;
        private final List<String> sequences;
        
        Pathway(int id, String name, List<String> sequences) {
            this.id = id;
            this.name = name;
            this.sequences = sequences;
        }
        
        public int getId() { return id; }
        public String getName() { return name; }
        public List<String> getSequences() { return sequences; }
        public String getSequence(int level) { 
            return sequences.get(9 - level); 
        }
    }
    
    // Beyonder class to represent a character
    static class Beyonder {
        private String name;
        private Pathway pathway;
        private int sequence;
        private Epoch epoch;
        private Church church;
        
        public Beyonder(String name, Pathway pathway, int sequence, Epoch epoch, Church church) {
            this.name = name;
            this.pathway = pathway;
            this.sequence = sequence;
            this.epoch = epoch;
            this.church = church;
        }
        
        public String getSequenceName() {
            return pathway.getSequence(sequence);
        }
        
        public String getPotionName() {
            return pathway.getSequence(sequence) + " Potion";
        }
        
        public String getSequenceClass() {
            if (sequence >= 7) return "Low Sequence";
            else if (sequence >= 4) return "Mid Sequence";
            else if (sequence >= 2) return "High Sequence";
            else if (sequence == 1) return "Angel/King of Angels";
            else return "True God";
        }
        
        public List<String> getAbilities() {
            List<String> abilities = new ArrayList<>();
            
            switch (pathway) {
                case FOOL:
                    switch (sequence) {
                        case 9: abilities.addAll(Arrays.asList("Spiritual Vision", "Divination", "Danger Premonition")); break;
                        case 8: abilities.addAll(Arrays.asList("Enhanced Agility", "Paper Figurine Substitutes", "Flame Jumping")); break;
                        case 7: abilities.addAll(Arrays.asList("Illusion Creation", "Air Bullets", "Flame Control")); break;
                        case 6: abilities.addAll(Arrays.asList("Puppet Creation", "Thread Control", "Enhanced Manipulation")); break;
                        case 5: abilities.addAll(Arrays.asList("Face Changing", "Body Morphing", "Identity Theft")); break;
                        case 4: abilities.addAll(Arrays.asList("Marionette Control", "Spirit Body Threads", "Mass Manipulation")); break;
                        case 3: abilities.addAll(Arrays.asList("Bizarre Magic", "Reality Distortion", "Luck Manipulation")); break;
                        case 2: abilities.addAll(Arrays.asList("Historical Projection", "Time Manipulation", "Ancient Knowledge")); break;
                        case 1: abilities.addAll(Arrays.asList("Miracle Invocation", "Fate Control", "Divine Authority")); break;
                        case 0: abilities.addAll(Arrays.asList("Omniscience", "Reality Rewriting", "Universal Authority")); break;
                    }
                    break;
                    
                case TYRANT:
                    switch (sequence) {
                        case 9: abilities.addAll(Arrays.asList("Enhanced Swimming", "Water Walking", "Storm Resistance")); break;
                        case 8: abilities.addAll(Arrays.asList("Berserk State", "Enhanced Strength", "Rage Amplification")); break;
                        case 7: abilities.addAll(Arrays.asList("Wind Control", "Weather Prediction", "Sea Navigation")); break;
                        case 6: abilities.addAll(Arrays.asList("Lightning Control", "Storm Summoning", "Wind Blessing")); break;
                        case 5: abilities.addAll(Arrays.asList("Sea Control", "Tsunami Creation", "Ocean Authority")); break;
                        case 4: abilities.addAll(Arrays.asList("Thunder God Powers", "Divine Lightning", "Storm Domain")); break;
                        case 3: abilities.addAll(Arrays.asList("Ocean Songs", "Sea Creature Control", "Water Mastery")); break;
                        case 2: abilities.addAll(Arrays.asList("Sea Dominion", "Naval Authority", "Ocean King Powers")); break;
                        case 1: abilities.addAll(Arrays.asList("Weather Control", "Storm Authority", "Natural Disaster Control")); break;
                        case 0: abilities.addAll(Arrays.asList("Absolute Storm Control", "Natural Authority", "Calamity Dominion")); break;
                    }
                    break;
                    
                case VISIONARY:
                    switch (sequence) {
                        case 9: abilities.addAll(Arrays.asList("Psychological Analysis", "Emotion Reading", "Mental Observation")); break;
                        case 8: abilities.addAll(Arrays.asList("Mental Treatment", "Psychological Therapy", "Mind Reading")); break;
                        case 7: abilities.addAll(Arrays.asList("Psychological Analysis", "Behavior Prediction", "Mental Mapping")); break;
                        case 6: abilities.addAll(Arrays.asList("Hypnosis", "Mental Suggestion", "Consciousness Control")); break;
                        case 5: abilities.addAll(Arrays.asList("Psychology Mastery", "Mental Manipulation", "Behavioral Control")); break;
                        case 4: abilities.addAll(Arrays.asList("Dream Walking", "Nightmare Creation", "Subconscious Control")); break;
                        case 3: abilities.addAll(Arrays.asList("Mental Projection", "Fear Manifestation", "Dream Control")); break;
                        case 2: abilities.addAll(Arrays.asList("Mind Control", "Mental Domination", "Consciousness Manipulation")); break;
                        case 1: abilities.addAll(Arrays.asList("Reality Writing", "Concept Creation", "Universal Storytelling")); break;
                        case 0: abilities.addAll(Arrays.asList("Omniscient Vision", "Reality Control", "Universal Consciousness")); break;
                    }
                    break;
                    
                case SUN:
                    switch (sequence) {
                        case 9: abilities.addAll(Arrays.asList("Inspiring Songs", "Morale Boost", "Performance Magic")); break;
                        case 8: abilities.addAll(Arrays.asList("Knowledge Seeking", "Learning Enhancement", "Wisdom Gain")); break;
                        case 7: abilities.addAll(Arrays.asList("Contract Magic", "Truth Binding", "Legal Authority")); break;
                        case 6: abilities.addAll(Arrays.asList("Light Magic", "Purification", "Divine Blessing")); break;
                        case 5: abilities.addAll(Arrays.asList("Solar Power", "Light Control", "Radiant Authority")); break;
                        case 4: abilities.addAll(Arrays.asList("Dawn Powers", "Light Mastery", "Solar Blessing")); break;
                        case 3: abilities.addAll(Arrays.asList("Church Authority", "Divine Power", "Sacred Control")); break;
                        case 2: abilities.addAll(Arrays.asList("Imagination Power", "Concept Creation", "Creative Authority")); break;
                        case 1: abilities.addAll(Arrays.asList("Abolition Power", "Destruction Authority", "Divine Negation")); break;
                        case 0: abilities.addAll(Arrays.asList("Solar Dominion", "Light Authority", "Divine Sun Control")); break;
                    }
                    break;
                    
                default:
                    abilities.add("Pathway-specific abilities based on sequence level");
                    break;
            }
            
            return abilities;
        }
        
        public void displayBeyonderInfo() {
            System.out.println("=== BEYONDER PROFILE ===");
            System.out.println("Name: " + name);
            System.out.println("Epoch: " + epoch.getDescription());
            System.out.println("Church Affiliation: " + church.getName());
            System.out.println("Pathway: " + pathway.getName());
            System.out.println("Sequence: " + sequence + " (" + getSequenceName() + ")");
            System.out.println("Potion: " + getPotionName());
            System.out.println("Class: " + getSequenceClass());
            System.out.println("\nBeyonder Abilities:");
            
            List<String> abilities = getAbilities();
            for (int i = 0; i < abilities.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + abilities.get(i));
            }
            
            System.out.println("\nPathway Description:");
            System.out.println("  The " + pathway.getName() + " pathway focuses on " + getPathwayDescription());
            
            System.out.println("\nSequence Advancement:");
            System.out.println("  Current: Sequence " + sequence + " - " + getSequenceName());
            if (sequence > 0) {
                System.out.println("  Next: Sequence " + (sequence - 1) + " - " + pathway.getSequence(sequence - 1));
            } else {
                System.out.println("  You have reached the pinnacle of this pathway!");
            }
            
            displayEpochInfluence();
            displayChurchInfluence();
        }
        
        private String getPathwayDescription() {
            switch (pathway) {
                case FOOL: return "mystery, divination, and manipulation of fate and probability.";
                case TYRANT: return "storms, seas, and natural disasters with overwhelming power.";
                case VISIONARY: return "psychology, dreams, and mental manipulation.";
                case SUN: return "light, purification, and divine authority.";
                case WHITE_TOWER: return "knowledge, research, and intellectual pursuits.";
                case RED_PRIEST: return "war, conquest, and strategic manipulation.";
                case DEMONESS: return "assassination, seduction, and catastrophic powers.";
                case DEATH: return "spirits, undeath, and the mysteries of mortality.";
                case MOTHER: return "nature, harvest, and life-giving powers.";
                case MOON: return "potions, transformation, and lunar mysteries.";
                default: return "unique mystical powers and supernatural abilities.";
            }
        }
        
        private void displayEpochInfluence() {
            System.out.println("\nEpoch Influence:");
            switch (epoch) {
                case FIRST_EPOCH:
                    System.out.println("  Ancient powers are more accessible, but knowledge is fragmented.");
                    break;
                case SECOND_EPOCH:
                    System.out.println("  Dark and chaotic energies enhance destructive abilities.");
                    break;
                case THIRD_EPOCH:
                    System.out.println("  Catastrophic events amplify disaster-related powers.");
                    break;
                case FOURTH_EPOCH:
                    System.out.println("  Divine authorities are stronger, but more restrictive.");
                    break;
                case FIFTH_EPOCH:
                    System.out.println("  Technology and mysticism blend, offering hybrid abilities.");
                    break;
            }
        }
        
        private void displayChurchInfluence() {
            System.out.println("\nChurch Benefits:");
            switch (church) {
                case EVERNIGHT_GODDESS:
                    System.out.println("  Enhanced stealth abilities and dream-related powers.");
                    break;
                case LORD_OF_STORMS:
                    System.out.println("  Amplified storm and weather control abilities.");
                    break;
                case ETERNAL_BLAZING_SUN:
                    System.out.println("  Strengthened light and purification powers.");
                    break;
                case EARTH_MOTHER:
                    System.out.println("  Enhanced nature and harvest-related abilities.");
                    break;
                case GOD_OF_KNOWLEDGE:
                    System.out.println("  Accelerated learning and enhanced analytical abilities.");
                    break;
                case GOD_OF_STEAM:
                    System.out.println("  Improved technology integration and mechanical abilities.");
                    break;
                case GOD_OF_COMBAT:
                    System.out.println("  Enhanced combat prowess and strategic thinking.");
                    break;
                case NONE:
                    System.out.println("  Freedom from church restrictions but lack of divine support.");
                    break;
            }
        }
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║              LORD OF THE MYSTERIES - BEYONDER SYSTEM         ║");
        System.out.println("║                  Welcome to the Mystical World               ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝\n");
        
        try {
            // Get user input
            System.out.print("Enter your Beyonder name: ");
            String name = scanner.nextLine();
            
            // Select Epoch
            System.out.println("\n=== SELECT EPOCH ===");
            Epoch[] epochs = Epoch.values();
            for (int i = 0; i < epochs.length; i++) {
                System.out.println((i + 1) + ". " + epochs[i].getDescription());
            }
            System.out.print("Choose epoch (1-" + epochs.length + "): ");
            int epochChoice = Integer.parseInt(scanner.nextLine()) - 1;
            Epoch selectedEpoch = epochs[epochChoice];
            
            // Select Church
            System.out.println("\n=== SELECT CHURCH AFFILIATION ===");
            Church[] churches = Church.values();
            for (int i = 0; i < churches.length; i++) {
                System.out.println((i + 1) + ". " + churches[i].getName());
            }
            System.out.print("Choose church (1-" + churches.length + "): ");
            int churchChoice = Integer.parseInt(scanner.nextLine()) - 1;
            Church selectedChurch = churches[churchChoice];
            
            // Select Pathway
            System.out.println("\n=== SELECT PATHWAY ===");
            Pathway[] pathways = {Pathway.FOOL, Pathway.TYRANT, Pathway.VISIONARY, Pathway.SUN, 
                                Pathway.WHITE_TOWER, Pathway.RED_PRIEST, Pathway.DEMONESS, 
                                Pathway.DEATH, Pathway.MOTHER, Pathway.MOON};
            for (int i = 0; i < pathways.length; i++) {
                System.out.println((i + 1) + ". " + pathways[i].getName());
            }
            System.out.print("Choose pathway (1-" + pathways.length + "): ");
            int pathwayChoice = Integer.parseInt(scanner.nextLine()) - 1;
            Pathway selectedPathway = pathways[pathwayChoice];
            
            // Select Sequence
            System.out.println("\n=== SELECT SEQUENCE ===");
            System.out.println("Sequences for " + selectedPathway.getName() + " pathway:");
            for (int i = 0; i <= 9; i++) {
                System.out.println("Sequence " + i + ": " + selectedPathway.getSequence(i));
            }
            System.out.print("Choose sequence (0-9): ");
            int sequence = Integer.parseInt(scanner.nextLine());
            
            // Create and display Beyonder
            System.out.println("\n" + "=".repeat(60));
            Beyonder beyonder = new Beyonder(name, selectedPathway, sequence, selectedEpoch, selectedChurch);
            beyonder.displayBeyonderInfo();
            
            // Additional options
            System.out.println("\n" + "=".repeat(60));
            System.out.println("Would you like to:");
            System.out.println("1. Create another Beyonder");
            System.out.println("2. View pathway advancement tree");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");
            
            int option = Integer.parseInt(scanner.nextLine());
            if (option == 1) {
                main(args); // Recursively create another
            } else if (option == 2) {
                displayPathwayTree(selectedPathway);
            }
            
        } catch (Exception e) {
            System.out.println("Invalid input! Please run the program again.");
        } finally {
            scanner.close();
        }
    }
    
    private static void displayPathwayTree(Pathway pathway) {
        System.out.println("\n=== " + pathway.getName().toUpperCase() + " PATHWAY ADVANCEMENT TREE ===");
        List<String> sequences = pathway.getSequences();
        
        for (int i = 0; i < sequences.size(); i++) {
            String prefix = (i == 0) ? "║ GOD  " : (i == 1) ? "║ ANGEL" : "║ SEQ " + (9-i);
            System.out.println(prefix + " │ " + sequences.get(i));
            if (i < sequences.size() - 1) {
                System.out.println("║      │");
                System.out.println("║      ▼");
            }
        }
        System.out.println("╚═══════════════════════════════════════════════════════════════╝");
    }
}