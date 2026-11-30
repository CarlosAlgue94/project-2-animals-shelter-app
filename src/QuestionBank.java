public class QuestionBank {
    private Question[] questions;

    public QuestionBank() {
        this.questions = new Question[60];
    }

    public void loadQuestions() {
        this.questions[0] = new Question("What is the only part of the body where dogs have functional sweat glands to regulate their temperature?", "Dogs", new Answer[] {
                new Answer('a', "On their tongue and snout", false),
                new Answer('b', "On the pads of their paws", true),
                new Answer('c', "Behind their ears", false)
        });

        this.questions[1] = new Question("What range of colors can dogs primarily perceive due to their dichromatic vision?", "Dogs", new Answer[] {
                new Answer('a', "Shades of blue and yellow", true),
                new Answer('b', "Shades of red and green", false),
                new Answer('c', "Only grayscale", false)
        });

        this.questions[2] = new Question("Which compound found in chocolate is highly toxic to dogs?", "Dogs", new Answer[] {
                new Answer('a', "Lactose", false),
                new Answer('b', "Fructose", false),
                new Answer('c', "Theobromine", true)
        });

        this.questions[3] = new Question("How many permanent teeth does a healthy adult dog have in total?", "Dogs", new Answer[] {
                new Answer('a', "32 teeth", false),
                new Answer('b', "42 teeth", true),
                new Answer('c', "48 teeth", false)
        });

        this.questions[4] = new Question("Which dog breed is known for not barking conventionally and instead making a sound similar to yodeling?", "Dogs", new Answer[] {
                new Answer('a', "Basenji", true),
                new Answer('b', "Shiba Inu", false),
                new Answer('c', "Whippet", false)
        });

        this.questions[5] = new Question("What is the normal resting body temperature of an adult dog?", "Dogs", new Answer[] {
                new Answer('a', "Between 36.0 °C and 37.2 °C", false),
                new Answer('b', "Between 38.0 °C and 39.2 °C", true),
                new Answer('c', "Between 40.0 °C and 41.0 °C", false)
        });

        this.questions[6] = new Question("What is the function of the vomeronasal organ (or Jacobson's organ) located in the roof of a dog's mouth?", "Dogs", new Answer[] {
                new Answer('a', "Regulating saliva production during digestion", false),
                new Answer('b', "Detecting pheromones and chemical signals", true),
                new Answer('c', "Balancing internal ear pressure", false)
        });

        this.questions[7] = new Question("What physical trait distinguishes the Chow Chow and the Shar Pei from the vast majority of other dog breeds?", "Dogs", new Answer[] {
                new Answer('a', "They lack retractable claws on their hind legs", false),
                new Answer('b', "They have a blue-black tongue", true),
                new Answer('c', "They possess a double row of incisor teeth", false)
        });

        this.questions[8] = new Question("What was the name of the Soviet stray dog that became the first living creature to orbit the Earth in 1957?", "Dogs", new Answer[] {
                new Answer('a', "Belka", false),
                new Answer('b', "Strelka", false),
                new Answer('c', "Laika", true)
        });

        this.questions[9] = new Question("Which eye structure allows dogs to see much better than humans in low-light conditions?", "Dogs", new Answer[] {
                new Answer('a', "The tapetum lucidum", true),
                new Answer('b', "The fovea centralis", false),
                new Answer('c', "The ciliary body", false)
        });

        this.questions[10] = new Question("Approximately how long is a female dog's gestation period?", "Dogs", new Answer[] {
                new Answer('a', "About 45 days", false),
                new Answer('b', "About 63 days", true),
                new Answer('c', "About 90 days", false)
        });

        this.questions[11] = new Question("What does a dog's yawn generally indicate when it is not sleepy and hasn't just woken up?", "Dogs", new Answer[] {
                new Answer('a', "A calming signal in response to stress or discomfort", true),
                new Answer('b', "A direct invitation to play or run", false),
                new Answer('c', "A lack of oxygen due to overheating", false)
        });

        this.questions[12] = new Question("Which breed is recognized as the fastest in the world, capable of reaching speeds of around 72 km/h (45 mph)?", "Dogs", new Answer[] {
                new Answer('a', "Greyhound", true),
                new Answer('b', "Weimaraner", false),
                new Answer('c', "Doberman Pinscher", false)
        });

        this.questions[13] = new Question("What unique physical feature on every dog is equivalent to a human fingerprint?", "Dogs", new Answer[] {
                new Answer('a', "The pattern of spots on the roof of their mouth", false),
                new Answer('b', "The pattern of ridges and creases on their nose", true),
                new Answer('c', "The exact shape of the folds in their ears", false)
        });

        this.questions[14] = new Question("Which giant breed originating in Switzerland is historically famous for rescuing people lost in the snow of the Alps?", "Dogs", new Answer[] {
                new Answer('a', "Newfoundland", false),
                new Answer('b', "Saint Bernard", true),
                new Answer('c', "Great Dane", false)
        });

        this.questions[15] = new Question("Why are puppies born with their eyes and ear canals completely closed?", "Dogs", new Answer[] {
                new Answer('a', "To prevent infections from amniotic fluid during birth", false),
                new Answer('b', "Because their nervous system is still immature and finishes developing after birth", true),
                new Answer('c', "Because their skull does not yet have room to house the eyeballs", false)
        });

        this.questions[16] = new Question("Which Mexican dog breed is almost completely hairless due to a dominant genetic mutation?", "Dogs", new Answer[] {
                new Answer('a', "Chihuahua", false),
                new Answer('b', "Xoloitzcuintli", true),
                new Answer('c', "Rhodesian Ridgeback", false)
        });

        this.questions[17] = new Question("What function do the vibrissae (whiskers) located on a dog's muzzle and above its eyes serve?", "Dogs", new Answer[] {
                new Answer('a', "Protecting the skin from sunburn", false),
                new Answer('b', "Acting as tactile sensors that detect air currents and nearby objects", true),
                new Answer('c', "Filtering out dust before it enters the nostrils", false)
        });

        this.questions[18] = new Question("From which wild species are all modern domestic dogs directly descended?", "Dogs", new Answer[] {
                new Answer('a', "The Eurasian golden jackal", false),
                new Answer('b', "An extinct population of gray wolf", true),
                new Answer('c', "The common red fox", false)
        });

        this.questions[19] = new Question("Why do dogs often walk in circles before lying down to sleep?", "Dogs", new Answer[] {
                new Answer('a', "To stimulate blood circulation in their paws", false),
                new Answer('b', "It is an inherited instinct to flatten grass and check for potential dangers", true),
                new Answer('c', "To align their body with the Earth's magnetic field", false)
        });

        this.questions[20] = new Question("What taste sensation are cats unable to detect due to a genetic mutation in their taste receptors?", "Cats", new Answer[] {
                new Answer('a', "Sweetness", true),
                new Answer('b', "Bitterness", false),
                new Answer('c', "Saltiness", false)
        });

        this.questions[21] = new Question("How many toes does a typical domestic cat have in total across all four paws?", "Cats", new Answer[] {
                new Answer('a', "16 toes", false),
                new Answer('b', "18 toes", true),
                new Answer('c', "20 toes", false)
        });

        this.questions[22] = new Question("What is the scientific term for a group of cats?", "Cats", new Answer[] {
                new Answer('a', "A clowder", true),
                new Answer('b', "A pack", false),
                new Answer('c', "A parliament", false)
        });

        this.questions[23] = new Question("Which anatomical feature allows cats to squeeze through any opening their head can fit into?", "Cats", new Answer[] {
                new Answer('a', "Their free-floating collarbones (clavicles)", true),
                new Answer('b', "Their hollow leg bones", false),
                new Answer('c', "Their lack of a sternum", false)
        });

        this.questions[24] = new Question("How many permanent teeth does an adult domestic cat have?", "Cats", new Answer[] {
                new Answer('a', "26 teeth", false),
                new Answer('b', "30 teeth", true),
                new Answer('c', "36 teeth", false)
        });

        this.questions[25] = new Question("Which cat breed is naturally tailless due to a spontaneous genetic mutation originating on an island in the Irish Sea?", "Cats", new Answer[] {
                new Answer('a', "Manx", true),
                new Answer('b', "Scottish Fold", false),
                new Answer('c', "Abyssinian", false)
        });

        this.questions[26] = new Question("What is the primary purpose of a cat's slow blink directed at a human or another cat?", "Cats", new Answer[] {
                new Answer('a', "Clearing dust from the cornea", false),
                new Answer('b', "Communicating trust, affection, and non-aggression", true),
                new Answer('c', "Adjusting pupil dilation to bright light", false)
        });

        this.questions[27] = new Question("Approximately what percentage of their lives do domestic cats spend sleeping?", "Cats", new Answer[] {
                new Answer('a', "About 40%", false),
                new Answer('b', "About 50%", false),
                new Answer('c', "About 70%", true)
        });

        this.questions[28] = new Question("What is the name of the first cat launched into space by France in 1963?", "Cats", new Answer[] {
                new Answer('a', "Félicette", true),
                new Answer('b', "Belka", false),
                new Answer('c', "Minette", false)
        });

        this.questions[29] = new Question("What are the backward-facing spines on a cat's tongue called that help with grooming and stripping meat from bones?", "Cats", new Answer[] {
                new Answer('a', "Papillae", true),
                new Answer('b', "Villi", false),
                new Answer('c', "Cilia", false)
        });

        this.questions[30] = new Question("Which common household flower is fatally toxic to cats, even in tiny amounts like pollen or vase water?", "Cats", new Answer[] {
                new Answer('a', "Lilies", true),
                new Answer('b', "Roses", false),
                new Answer('c', "Orchids", false)
        });

        this.questions[31] = new Question("What is a cat's normal resting heart rate in beats per minute?", "Cats", new Answer[] {
                new Answer('a', "60 to 90 bpm", false),
                new Answer('b', "140 to 220 bpm", true),
                new Answer('c', "250 to 300 bpm", false)
        });

        this.questions[32] = new Question("Why do adult domestic cats typically meow at humans, whereas they rarely meow at other adult cats?", "Cats", new Answer[] {
                new Answer('a', "Their vocal cords only develop fully around humans", false),
                new Answer('b', "They learned it is an effective way to get human attention and resources", true),
                new Answer('c', "Other cats cannot hear the frequency of a meow", false)
        });

        this.questions[33] = new Question("Which wild feline species is the direct ancestor of the modern domestic cat?", "Cats", new Answer[] {
                new Answer('a', "The African wildcat (Felis lybica)", true),
                new Answer('b', "The Eurasian lynx", false),
                new Answer('c', "The ocelot", false)
        });

        this.questions[34] = new Question("What is the name of the reflex that allows a falling cat to twist its body and land on its feet?", "Cats", new Answer[] {
                new Answer('a', "The righting reflex", true),
                new Answer('b', "The Moro reflex", false),
                new Answer('c', "The vestibulo-ocular reflex", false)
        });

        this.questions[35] = new Question("Which ancient civilization worshipped cats as sacred animals and associated them with the goddess Bastet?", "Cats", new Answer[] {
                new Answer('a', "Ancient Egypt", true),
                new Answer('b', "Ancient Rome", false),
                new Answer('c', "Mesopotamia", false)
        });

        this.questions[36] = new Question("What is the frequency range (in Hertz) of a domestic cat's purr, which is believed to promote tissue healing?", "Cats", new Answer[] {
                new Answer('a', "5 to 15 Hz", false),
                new Answer('b', "25 to 150 Hz", true),
                new Answer('c', "200 to 400 Hz", false)
        });

        this.questions[37] = new Question("Which cat breed is known for having folded ears caused by a dominant gene affecting cartilage?", "Cats", new Answer[] {
                new Answer('a', "Scottish Fold", true),
                new Answer('b', "Maine Coon", false),
                new Answer('c', "Ragdoll", false)
        });

        this.questions[38] = new Question("What is the name of the third eyelid that moves diagonally across a cat's eye to protect and moisten it?", "Cats", new Answer[] {
                new Answer('a', "The nictitating membrane", true),
                new Answer('b', "The sclera", false),
                new Answer('c', "The conjunctiva", false)
        });

        this.questions[39] = new Question("Which cat breed holds the Guinness World Record for being the longest domestic cat breed?", "Cats", new Answer[] {
                new Answer('a', "Maine Coon", true),
                new Answer('b', "Siamese", false),
                new Answer('c', "Sphynx", false)
        });

        this.questions[40] = new Question("Which common fruit contains a compound called persin that is highly toxic to pet birds?", "Birds", new Answer[] {
                new Answer('a', "Avocado", true),
                new Answer('b', "Banana", false),
                new Answer('c', "Blueberry", false)
        });

        this.questions[41] = new Question("What is the name of the vocal organ located at the base of a bird's trachea that allows parrots to mimic human speech?", "Birds", new Answer[] {
                new Answer('a', "The syrinx", true),
                new Answer('b', "The larynx", false),
                new Answer('c', "The pharynx", false)
        });

        this.questions[42] = new Question("Which small Australian parrot is the most popular pet bird species in the world?", "Birds", new Answer[] {
                new Answer('a', "The budgerigar (budgie)", true),
                new Answer('b', "The cockatiel", false),
                new Answer('c', "The lovebird", false)
        });

        this.questions[43] = new Question("Why are non-stick cookware fumes (like overheated Teflon) fatal to pet birds?", "Birds", new Answer[] {
                new Answer('a', "Birds have an extremely efficient respiratory system that rapidly absorbs toxic gases", true),
                new Answer('b', "The fumes instantly paralyze their digestive tract", false),
                new Answer('c', "The particles coat their feathers and cause hypothermia", false)
        });

        this.questions[44] = new Question("How are a parrot's toes arranged to help them climb and grasp objects?", "Birds", new Answer[] {
                new Answer('a', "Two toes pointing forward and two pointing backward (zygodactyl)", true),
                new Answer('b', "Three toes pointing forward and one pointing backward", false),
                new Answer('c', "All four toes pointing forward", false)
        });

        this.questions[45] = new Question("What is the fleshy, waxy structure located above the beak of budgerigars and parrots that often indicates sex in budgies?", "Birds", new Answer[] {
                new Answer('a', "The cere", true),
                new Answer('b', "The wattle", false),
                new Answer('c', "The comb", false)
        });

        this.questions[46] = new Question("Which African parrot species is famous for having the cognitive ability of a human toddler and a vocabulary of hundreds of words?", "Birds", new Answer[] {
                new Answer('a', "African Grey Parrot", true),
                new Answer('b', "Senegal Parrot", false),
                new Answer('c', "Meyer's Parrot", false)
        });

        this.questions[47] = new Question("What is the primary function of a cuttlebone placed inside a pet bird's cage?", "Birds", new Answer[] {
                new Answer('a', "Providing a rich source of calcium and helping keep the beak trimmed", true),
                new Answer('b', "Acting as a sponge to absorb excess moisture in the cage", false),
                new Answer('c', "Serving as nesting material for female birds", false)
        });

        this.questions[48] = new Question("What are newly growing feathers encased in a protective keratin sheath called?", "Birds", new Answer[] {
                new Answer('a', "Pin feathers (or blood feathers)", true),
                new Answer('b', "Down feathers", false),
                new Answer('c', "Contour feathers", false)
        });

        this.questions[49] = new Question("What does it generally mean when a pet parrot grinds its beak softly before going to sleep?", "Birds", new Answer[] {
                new Answer('a', "It feels safe, relaxed, and content", true),
                new Answer('b', "It is experiencing severe dental pain", false),
                new Answer('c', "It is preparing to regurgitate food out of stress", false)
        });

        this.questions[50] = new Question("Which small crested parrot native to Australia is known for whistling tunes and having bright orange cheek patches?", "Birds", new Answer[] {
                new Answer('a', "Cockatiel", true),
                new Answer('b', "Sun Conure", false),
                new Answer('c', "Eclectus Parrot", false)
        });

        this.questions[51] = new Question("What is the name of the muscular pouch near a bird's throat used to temporarily store and soften food before digestion?", "Birds", new Answer[] {
                new Answer('a', "The crop", true),
                new Answer('b', "The gizzard", false),
                new Answer('c', "The cloaca", false)
        });

        this.questions[52] = new Question("Why should mirrors generally be avoided as toys for solitary pet birds like budgies or cockatiels?", "Birds", new Answer[] {
                new Answer('a', "The bird may become obsessed with its reflection, leading to stress and behavioral issues", true),
                new Answer('b', "Birds cannot see their own reflection due to ultraviolet vision", false),
                new Answer('c', "The glass reflects light at a frequency that damages their retinas", false)
        });

        this.questions[53] = new Question("Which parrot species exhibits extreme sexual dimorphism, where males are bright green and females are vibrant red and blue?", "Birds", new Answer[] {
                new Answer('a', "Eclectus Parrot", true),
                new Answer('b', "Scarlet Macaw", false),
                new Answer('c', "Blue-and-gold Macaw", false)
        });

        this.questions[54] = new Question("What gland located near the base of a bird's tail produces oil used during preening to waterproof feathers?", "Birds", new Answer[] {
                new Answer('a', "The uropygial gland (preen gland)", true),
                new Answer('b', "The sebaceous gland", false),
                new Answer('c', "The adrenal gland", false)
        });

        this.questions[55] = new Question("How long can large pet parrots like Macaws and Cockatoos live in captivity with proper care?", "Birds", new Answer[] {
                new Answer('a', "50 to 80 years or more", true),
                new Answer('b', "15 to 20 years", false),
                new Answer('c', "25 to 30 years", false)
        });

        this.questions[56] = new Question("Which small songbird, originally native to the Macaronesian islands, has been bred in captivity for centuries for its singing ability?", "Birds", new Answer[] {
                new Answer('a', "Domestic Canary", true),
                new Answer('b', "Zebra Finch", false),
                new Answer('c', "Java Sparrow", false)
        });

        this.questions[57] = new Question("What behavior in pet parrots involves rapid pupil dilation and contraction to express excitement, curiosity, or aggression?", "Birds", new Answer[] {
                new Answer('a', "Eye pinning", true),
                new Answer('b', "Head bobbing", false),
                new Answer('c', "Beak clicking", false)
        });

        this.questions[58] = new Question("Why is an all-seed diet considered unhealthy as the sole nutrition for most pet parrots?", "Birds", new Answer[] {
                new Answer('a', "It is excessively high in fat and deficient in essential vitamins like Vitamin A and calcium", true),
                new Answer('b', "Seeds contain natural toxins that accumulate in the liver over time", false),
                new Answer('c', "Parrots lack the digestive enzymes needed to break down seed hulls", false)
        });

        this.questions[59] = new Question("Which small, stocky African parrot species is famous for forming strong, affectionate pair bonds?", "Birds", new Answer[] {
                new Answer('a', "Lovebird (Agapornis)", true),
                new Answer('b', "Quaker Parrot", false),
                new Answer('c', "Lorikeet", false)
        });
    }

    public Question[] getRandomByCategory(String category, int amount) {

        Question[] categoryPool = new Question[20];
        int poolIndex = 0;
        for (int i = 0; i < this.questions.length; i++) {
            if (this.questions[i].getCategory().equalsIgnoreCase(category)) {
                categoryPool[poolIndex] = this.questions[i];
                poolIndex++;
            }
        }

        Question[] selectedQuestions = new Question[amount];
        int count = 0;
        while (count < amount) {
            int randomIndex = (int) (Math.random() * poolIndex);
            Question candidate = categoryPool[randomIndex];

            if (!isAlreadySelected(selectedQuestions, candidate, count)) {
                selectedQuestions[count] = candidate;
                count++;
            }
        }

        return selectedQuestions;
    }

    private boolean isAlreadySelected(Question[] selected, Question candidate, int currentCount) {
        for (int i = 0; i < currentCount; i++) {
            if (selected[i].equals(candidate)) {
                return true;
            }
        }
        return false;
    }
}