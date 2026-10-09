package com.ominiyet.system.config.db;

import com.ominiyet.system.entity.auth.Role;
import com.ominiyet.system.entity.auth.User;
import com.ominiyet.system.entity.auth.UserRole;
import com.ominiyet.system.enums.auth.AuthProvider;
import com.ominiyet.system.repository.auth.RoleRepository;
import com.ominiyet.system.repository.auth.UserRepository;
import com.ominiyet.system.util.PhoneUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PhoneUtil phoneUtil;
    private final PasswordEncoder passwordEncoder;
    private final com.ominiyet.system.repository.content.HeroSlideRepository heroSlideRepository;
    private final com.ominiyet.system.repository.content.WhySriLankaRepository whySriLankaRepository;
    private final com.ominiyet.system.repository.content.DestinationRepository destinationRepository;
    private final com.ominiyet.system.repository.content.UnmissableSpotRepository unmissableSpotRepository;
    private final com.ominiyet.system.repository.content.ExperienceRepository experienceRepository;
    private final com.ominiyet.system.repository.content.IslandEventRepository islandEventRepository;
    private final com.ominiyet.system.repository.content.TourPackageRepository tourPackageRepository;
    private final com.ominiyet.system.repository.content.MonthSeasonRepository monthSeasonRepository;
    private final com.ominiyet.system.repository.content.RegionGuideRepository regionGuideRepository;
    private final com.ominiyet.system.repository.content.WhyOminiyetSectionRepository whyOminiyetSectionRepository;
    private final com.ominiyet.system.repository.content.WhyOminiyetFeatureRepository whyOminiyetFeatureRepository;
    private final com.ominiyet.system.repository.vehicle.VehicleRepository vehicleRepository;
    private final com.ominiyet.system.repository.vehicle.AirportTransferRepository airportTransferRepository;
    private final com.ominiyet.system.repository.vehicle.VehicleBookingRepository vehicleBookingRepository;

    @Value("${app.init.host.phone:714911257}")
    private String hostPhone;

    @Value("${app.init.host.country-code:+94}")
    private String hostCountryCode;

    @Value("${app.init.host.first-name:Hasika}")
    private String hostFirstName;

    @Value("${app.init.host.last-name:Sandaruwan}")
    private String hostLastName;

    @Value("${app.init.host.email:contact@ominiyet.com}")
    private String hostEmail;

    @Value("${app.init.host.password:Admin@1234}")
    private String hostPassword;

    private static final Map<String, String> SYSTEM_ROLES = Map.of(
            "HOST",    "Host Administrator",
            "ADMIN",   "Administrator",
            "USER",    "Registered User",
            "MANAGER", "Villa Manager"
    );

    @Override
    @Transactional
    public void run(String... args) {
        seedRoles();
        seedHostUser();
        seedHeroSlides();
        seedWhySriLankaReasons();
        seedDestinations();
        seedUnmissableSpots();
        seedExperiences();
        seedIslandEvents();
        seedTourPackages();
        seedMonthSeasons();
        seedRegionGuides();
        seedWhyOminiyet();
        seedVehicles();
        seedAirportTransfers();
        seedVehicleBookings();
    }

    private void seedHeroSlides() {
        if (heroSlideRepository.count() == 0) {
            List<com.ominiyet.system.entity.content.HeroSlide> initialSlides = List.of(
                    com.ominiyet.system.entity.content.HeroSlide.builder()
                            .imageUrl("https://srilankatravellife.com/wp-content/uploads/2025/11/Sigiriya_Rock_fortress.webp")
                            .location("SIGIRIYA ROCK FORTRESS")
                            .label("Ancient Wonder of the World")
                            .subTitle("Rise above the clouds at the 5th-century citadel carved into volcanic rock.")
                            .displayOrder(1)
                            .isActive(true)
                            .primaryButtonText("Browse Packages")
                            .primaryButtonLink("#packages")
                            .showPrimaryButton(true)
                            .secondaryButtonText("Chat on WhatsApp")
                            .secondaryButtonLink("https://wa.me/94706459413")
                            .showSecondaryButton(true)
                            .destinationName("Sigiriya")
                            .destinationImage("https://images.unsplash.com/photo-1588592886965-11f85ca4cc05?w=200&q=70")
                            .build(),
                    com.ominiyet.system.entity.content.HeroSlide.builder()
                            .imageUrl("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTM99bNUvWQ6ja5IHXhcB5qH3SWNTmh3l58_QYCuJX83mD4ZDpOoqyIjR0a&s=10")
                            .location("ELLA NINE ARCH BRIDGE")
                            .label("The Bridge in the Mist")
                            .subTitle("Watch tea trains roll through jungle-clad arches in the heart of the highlands.")
                            .displayOrder(2)
                            .isActive(true)
                            .primaryButtonText("Browse Packages")
                            .primaryButtonLink("#packages")
                            .showPrimaryButton(true)
                            .secondaryButtonText("Chat on WhatsApp")
                            .secondaryButtonLink("https://wa.me/94706459413")
                            .showSecondaryButton(true)
                            .destinationName("Ella Bridge")
                            .destinationImage("https://images.unsplash.com/photo-1506905925346-21bda4d32df4?w=200&q=70")
                            .build(),
                    com.ominiyet.system.entity.content.HeroSlide.builder()
                            .imageUrl("https://djpadb6zmchmi.cloudfront.net/2020/05/4043_banner.jpg")
                            .location("HIKKADUWA BEACH")
                            .label("Coral Reef on the Doorstep")
                            .subTitle("Drift over rainbow reefs just metres from the shore on Sri Lanka's south coast.")
                            .displayOrder(3)
                            .isActive(true)
                            .primaryButtonText("Browse Packages")
                            .primaryButtonLink("#packages")
                            .showPrimaryButton(true)
                            .secondaryButtonText("Chat on WhatsApp")
                            .secondaryButtonLink("https://wa.me/94706459413")
                            .showSecondaryButton(true)
                            .destinationName("Hikkaduwa")
                            .destinationImage("https://images.unsplash.com/photo-1552465011-b4e21bf6e79a?w=200&q=70")
                            .build(),
                    com.ominiyet.system.entity.content.HeroSlide.builder()
                            .imageUrl("https://cdn.getyourguide.com/image/format=auto%2Cfit=crop%2Cgravity=auto%2Cquality=60%2Cwidth=400%2Cheight=265%2Cdpr=2/tour_img/4bf6462eb7c4ce946b194a1bb4339daa8fa16888d6a9bd6bfdf643249199373b.jpg")
                            .location("KANDY — HILL CAPITAL")
                            .label("Sacred City of the Highlands")
                            .subTitle("Home to the Temple of the Tooth and the last royal palace of Lankan kings.")
                            .displayOrder(4)
                            .isActive(true)
                            .primaryButtonText("Browse Packages")
                            .primaryButtonLink("#packages")
                            .showPrimaryButton(true)
                            .secondaryButtonText("Chat on WhatsApp")
                            .secondaryButtonLink("https://wa.me/94706459413")
                            .showSecondaryButton(true)
                            .build(),
                    com.ominiyet.system.entity.content.HeroSlide.builder()
                            .imageUrl("https://cdn.lakpura.com/cdn-cgi/image/width=1600,format=auto/cfimg/7/5/4/4/75440377d49878c938fd82293f9c5424.jpg")
                            .location("RAVANA FALLS, ELLA")
                            .label("Waterfalls Through the Jungle")
                            .subTitle("Cascading through dense forest, Ravana Falls is one of the island's widest drops.")
                            .displayOrder(5)
                            .isActive(true)
                            .primaryButtonText("Browse Packages")
                            .primaryButtonLink("#packages")
                            .showPrimaryButton(true)
                            .secondaryButtonText("Chat on WhatsApp")
                            .secondaryButtonLink("https://wa.me/94706459413")
                            .showSecondaryButton(true)
                            .build()
            );
            heroSlideRepository.saveAll(initialSlides);
            log.info("DataInitializer: seeded {} initial hero slider records.", initialSlides.size());
        }
    }

    private void seedWhySriLankaReasons() {
        if (whySriLankaRepository.count() == 0) {
            List<com.ominiyet.system.entity.content.WhySriLankaReason> initialReasons = List.of(
                    com.ominiyet.system.entity.content.WhySriLankaReason.builder()
                            .title("Travel + Leisure Top 50 – 2026")
                            .badge("Global Recognition")
                            .icon("🏆")
                            .shortDescription("Sri Lanka earned a coveted spot in Travel + Leisure's 50 Best Places 2026, celebrated for heritage, wildlife, and warm hospitality.")
                            .fullDescription("Global tastemakers and explorers have named Sri Lanka among the top 50 destinations worldwide for 2026. From misty tea terraces and ancient rock fortresses to golden palm-fringed coastlines, the island offers an unmatched compact biodiversity and authentic island luxury.")
                            .propertyDetails("Ominiyet Villa provides bespoke luxury excursions across the island, private chauffeur-driven luxury transport, curated tea plantation tastings, and dedicated 24/7 concierge hospitality.")
                            .locationName("Central Highlands & Cultural Triangle")
                            .latitude(7.2906)
                            .longitude(80.6337)
                            .imageUrl("https://images.unsplash.com/photo-1546708973-b339540b5162?w=1200&q=80")
                            .galleryImages("https://images.unsplash.com/photo-1546708973-b339540b5162?w=1200&q=80,https://images.unsplash.com/photo-1506905925346-21bda4d32df4?w=1200&q=80")
                            .bestTimeToVisit("Year-Round")
                            .displayOrder(1)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.WhySriLankaReason.builder()
                            .title("Blue Whale Season: Nov – Apr")
                            .badge("Ocean Marvel")
                            .icon("🐋")
                            .shortDescription("Mirissa is home to the world's largest congregation of blue whales. Book early — a once-in-a-lifetime ocean encounter.")
                            .fullDescription("Just a few nautical miles off Mirissa's coastline lies the deep Dondra submarine canyon trench, where the world's largest mammals—majestic Blue Whales, Sperm Whales, and pods of spinner dolphins—migrate in abundance during the calm seas of the southwest monsoon lull.")
                            .propertyDetails("Ominiyet Villa arranges private catamaran yacht charters, respectful marine biologist-guided safaris, and sunrise departures with gourmet breakfast boxes prepared by our private villa chef.")
                            .locationName("Mirissa Coastline, Southern Province")
                            .latitude(5.9496)
                            .longitude(80.4550)
                            .imageUrl("https://images.unsplash.com/photo-1568430462989-44163eb1752f?w=1200&q=80")
                            .galleryImages("https://images.unsplash.com/photo-1568430462989-44163eb1752f?w=1200&q=80,https://images.unsplash.com/photo-1544551763-46a013bb70d5?w=1200&q=80")
                            .bestTimeToVisit("November – April")
                            .displayOrder(2)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.WhySriLankaReason.builder()
                            .title("Kandy Esala Perahera Festival")
                            .badge("Cultural Grandeur")
                            .icon("🎪")
                            .shortDescription("Every July–August, Kandy hosts one of Asia's grandest festivals — decorated elephants, fire-dancers, and sacred relics.")
                            .fullDescription("A thousand-year-old procession celebrating the Sacred Tooth Relic of the Buddha. Over ten magical nights, the historic hill capital streets come alive with whip-crackers, acrobatic fire-spinners, traditional Kandyan drummers, and over 50 majestic caparisoned tusker elephants.")
                            .propertyDetails("Guests of Ominiyet Villa receive exclusive VIP grandstand balcony seats, private roundtrip chauffeured transfers, and escorted tours by veteran cultural historians.")
                            .locationName("Temple of the Sacred Tooth Relic, Kandy")
                            .latitude(7.2936)
                            .longitude(80.6413)
                            .imageUrl("https://images.unsplash.com/photo-1588592886965-11f85ca4cc05?w=1200&q=80")
                            .galleryImages("https://images.unsplash.com/photo-1588592886965-11f85ca4cc05?w=1200&q=80,https://cdn.getyourguide.com/image/format=auto%2Cfit=crop%2Cgravity=auto%2Cquality=60%2Cwidth=400%2Cheight=265%2Cdpr=2/tour_img/4bf6462eb7c4ce946b194a1bb4339daa8fa16888d6a9bd6bfdf643249199373b.jpg")
                            .bestTimeToVisit("July – August")
                            .displayOrder(3)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.WhySriLankaReason.builder()
                            .title("8 UNESCO Heritage Sites")
                            .badge("Ancient Heritage")
                            .icon("🌿")
                            .shortDescription("No island on earth packs in 8 UNESCO World Heritage Sites — from Sigiriya to Sinharaja Rainforest — all in one journey.")
                            .fullDescription("Sri Lanka has 8 world-renowned UNESCO World Heritage treasures: the 5th-century Sigiriya Rock Fortress, the Sacred City of Anuradhapura, the medieval ruins of Polonnaruwa, the cave monasteries of Dambulla, the Old Town of Galle Fort, the Sacred City of Kandy, the pristine Sinharaja Rainforest, and the Central Highlands.")
                            .propertyDetails("Ominiyet Villa provides fast-track UNESCO admission, private licensed archaeological guides, climate-controlled luxury transport, and customized heritage route planning.")
                            .locationName("Cultural Triangle & Sinharaja")
                            .latitude(7.9570)
                            .longitude(80.7603)
                            .imageUrl("https://srilankatravellife.com/wp-content/uploads/2025/11/Sigiriya_Rock_fortress.webp")
                            .galleryImages("https://srilankatravellife.com/wp-content/uploads/2025/11/Sigiriya_Rock_fortress.webp,https://images.unsplash.com/photo-1546708973-b339540b5162?w=1200&q=80")
                            .bestTimeToVisit("Year-Round")
                            .displayOrder(4)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.WhySriLankaReason.builder()
                            .title("World's Highest Leopard Density")
                            .badge("Wildlife Haven")
                            .icon("🦁")
                            .shortDescription("Yala National Park holds the planet's densest population of wild leopards, plus elephants, crocs, and 200 bird species.")
                            .fullDescription("Yala Block 1 is globally acknowledged for the highest concentration of the elusive Panthera pardus kotiya (Sri Lankan Leopard). Experience exhilarating dawn and sunset game drives through thorn scrub, rocky outcrops, and lagoons brimming with elephants, sloth bears, and crocodiles.")
                            .propertyDetails("Custom open-top luxury 4x4 safari jeeps, master wildlife naturalists, high-magnification binoculars, chilled refreshments, and direct private villa transfer.")
                            .locationName("Yala National Park (Block 1), Ruhuna")
                            .latitude(6.3703)
                            .longitude(81.5176)
                            .imageUrl("https://images.unsplash.com/photo-1534188753412-3e26d0d618d6?w=1200&q=80")
                            .galleryImages("https://images.unsplash.com/photo-1534188753412-3e26d0d618d6?w=1200&q=80,https://images.unsplash.com/photo-1549366021-9f761d450615?w=1200&q=80")
                            .bestTimeToVisit("February – October")
                            .displayOrder(5)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.WhySriLankaReason.builder()
                            .title("Easy to Reach from Everywhere")
                            .badge("Global Gateway")
                            .icon("✈️")
                            .shortDescription("Direct flights from Dubai (4h), Singapore (5.5h), London (10.5h). Colombo's Bandaranaike Airport is a well-connected hub.")
                            .fullDescription("Centrally anchored in the Indian Ocean, Sri Lanka is seamlessly accessible from major global transit hubs. Bandaranaike International Airport connects daily flights with the Middle East, Europe, Australia, and East Asia.")
                            .propertyDetails("VIP Airport Meet & Assist service right at the aerobridge, express immigration luggage clearance, and immediate seamless door-to-villa chauffeur transfer.")
                            .locationName("Bandaranaike International Airport (CMB) / Colombo")
                            .latitude(7.1808)
                            .longitude(79.8841)
                            .imageUrl("https://images.unsplash.com/photo-1436491865332-7a61a109cc05?w=1200&q=80")
                            .galleryImages("https://images.unsplash.com/photo-1436491865332-7a61a109cc05?w=1200&q=80,https://images.unsplash.com/photo-1506015391300-4802dc74de2e?w=1200&q=80")
                            .bestTimeToVisit("All Year Round")
                            .displayOrder(6)
                            .isActive(true)
                            .build()
            );
            whySriLankaRepository.saveAll(initialReasons);
            log.info("DataInitializer: seeded {} initial Why Sri Lanka reasons.", initialReasons.size());
        }
    }

    private void seedDestinations() {
        if (destinationRepository.count() == 0) {
            List<com.ominiyet.system.entity.content.Destination> initialDestinations = List.of(
                    com.ominiyet.system.entity.content.Destination.builder()
                            .slug("sigiriya")
                            .name("Sigiriya")
                            .region("cultural")
                            .regionLabel("Cultural Triangle")
                            .tag("UNESCO Heritage · Cultural Triangle")
                            .sub("5th century rock fortress rising 200m above the jungle")
                            .badgeText("#1 in 2026")
                            .badgeIcon("🔥")
                            .isLarge(true)
                            .imageUrl("https://images.unsplash.com/photo-1588592886965-11f85ca4cc05?w=1000&q=80")
                            .galleryImages("https://images.unsplash.com/photo-1588592886965-11f85ca4cc05?w=1200&q=80,https://srilankatravellife.com/wp-content/uploads/2025/11/Sigiriya_Rock_fortress.webp,https://images.unsplash.com/photo-1546708973-b339540b5162?w=1200&q=80")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=kYJvE22gU9s")
                            .overview("Often heralded as the Eighth Wonder of the World, Sigiriya is an ancient citadel built by King Kashyapa in the 5th century AD. Rising precipitously 200 meters from the central plains, the rock palace features breathtaking frescoes of heavenly maidens, a mirror-glazed wall etched with centuries of traveler poetry, and colossal lion paws guarding the final precipitous staircase.")
                            .bestMonths("January – September (Early Morning Climbs)")
                            .recommendedDuration("Full Day Excursion")
                            .distanceFromVilla("210 km (~4.5 hrs via Expressway)")
                            .ticketInfo("$36 USD (approx. LKR 11,500) per adult foreigner. Credit cards and foreign currency are accepted at the main entrance ticket building. Pre-purchasing or arriving before 7:00 AM avoids long summit staircase bottlenecks.")
                            .dressCode("Lightweight, breathable sports attire with sturdy walking shoes (1,200 steep metal steps). While shoulders and knees need not be covered on the rock summit, modest temple attire is required if you also visit neighboring Dambulla cave temples.")
                            .packingTips("High-SPF sun protection, wide-brim hat, minimum 1.5L drinking water, camera with neck strap, and light snacks. Avoid plastic bags as local macaques are inquisitive.")
                            .highlights("Lion Paw Gateway, 5th-Century Frescoes of the Cloud Maidens, Polished Mirror Wall with Ancient Graffiti, Royal Water & Boulder Gardens, Sunset view of Pidurangala Rock.")
                            .villaExperience("Ominiyet Villa arranges a private climate-controlled luxury vehicle with an English-speaking chauffeur-guide, an early 5:30 AM departure complete with a chef-packed breakfast hamper, express ticket assistance, and a peaceful evening return to our pool.")
                            .locationName("Sigiriya Rock Fortress, Central Province")
                            .latitude(7.9570)
                            .longitude(80.7603)
                            .displayOrder(1)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.Destination.builder()
                            .slug("ella")
                            .name("Ella")
                            .region("hills")
                            .regionLabel("Hill Country")
                            .tag("Hill Country · Trains")
                            .sub("Nine Arches Bridge & tea-scented mountain air")
                            .badgeText("Trending")
                            .badgeIcon("⚡")
                            .isLarge(false)
                            .imageUrl("https://images.unsplash.com/photo-1546853020-ca4909aef454?w=800&q=80")
                            .galleryImages("https://images.unsplash.com/photo-1546853020-ca4909aef454?w=1200&q=80,https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTM99bNUvWQ6ja5IHXhcB5qH3SWNTmh3l58_QYCuJX83mD4ZDpOoqyIjR0a&s=10,https://images.unsplash.com/photo-1506905925346-21bda4d32df4?w=1200&q=80")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=gT8Z0yP9e7k")
                            .overview("Tucked into the mist-shrouded green amphitheater of Sri Lanka's high country, Ella is a magnetic haven for hikers, photographers, and railway enthusiasts. Marvel at the colonial-era Nine Arches Bridge as vintage red diesel locomotives glide through lush tea slopes and emerald cloud forests.")
                            .bestMonths("Year-Round (Crispest views: January – May)")
                            .recommendedDuration("Full Day or Overnight Stay")
                            .distanceFromVilla("195 km (~3.5 hrs via Wellawaya)")
                            .ticketInfo("Access to the Nine Arches Bridge and Little Adam's Peak viewpoints is free. Reserved 1st Class observation train tickets cost $10 – $15 USD and should be booked weeks in advance.")
                            .dressCode("Comfortable hiking clothing with layers. Temperatures are warm and sunny by day (24°C) but quickly drop to a refreshing 16°C in the evenings.")
                            .packingTips("Hiking shoes with good traction for dirt tracks, rain poncho or umbrella, sunglasses, and camera with a wide lens.")
                            .highlights("Nine Arches Demodara Viaduct Train Crossings (approx. 9:30 AM, 11:45 AM & 3:30 PM), Little Adam's Peak 360° summit panoramic view, Ravana Falls cascade, Ceylon tea factory tasting tours.")
                            .villaExperience("We pre-book your scenic train observation car tickets, coordinate private pickup at the mountain platform, and prepare bespoke picnic hampers for a memorable highland excursion.")
                            .locationName("Ella & Demodara, Badulla District")
                            .latitude(6.8768)
                            .longitude(81.0608)
                            .displayOrder(2)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.Destination.builder()
                            .slug("kandy")
                            .name("Kandy")
                            .region("cultural")
                            .regionLabel("Cultural Triangle")
                            .tag("Culture · Heritage")
                            .sub("Temple of the Sacred Tooth Relic")
                            .badgeText("UNESCO")
                            .badgeIcon("🏛️")
                            .isLarge(false)
                            .imageUrl("https://images.unsplash.com/photo-1586861635167-e5223aadc9fe?w=800&q=80")
                            .galleryImages("https://images.unsplash.com/photo-1586861635167-e5223aadc9fe?w=1200&q=80,https://images.unsplash.com/photo-1588592886965-11f85ca4cc05?w=1200&q=80")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=q6EwqWpWcRk")
                            .overview("The last royal bastion of Sri Lankan monarchs, Kandy is anchored around an idyllic central lake encircled by rainforested peaks. It houses the sacred relic of the tooth of the Buddha within the venerated Sri Dalada Maligawa, serving as the epicentre of Buddhist culture and pageantry.")
                            .bestMonths("December – April & July/August (Esala Perahera)")
                            .recommendedDuration("Full Day Excursion")
                            .distanceFromVilla("180 km (~3.5 hrs via Central Expressway)")
                            .ticketInfo("Temple of the Tooth entry is $15 USD (~LKR 2,000). Royal Botanical Gardens entry is $10 USD (~LKR 3,000). Tickets available at on-site automated kiosks or ticketing counters.")
                            .dressCode("Strict Temple Code: Shoulders and knees MUST be covered in white or respectful muted attire. Shoes must be deposited at the outer counter. Bring thick socks as stone flagstones get hot in midday sun.")
                            .packingTips("Slip-on shoes for easy shoe-check, socks, lotus flower offering tokens, camera without flash inside inner shrines.")
                            .highlights("Sri Dalada Maligawa Puja ceremony with ceremonial drumming, Peradeniya Royal Botanic Orchid House, Kandy Lake promenade, Traditional Kandyan cultural dance performances.")
                            .villaExperience("Private cultural historian guides, VIP front-row seating during festive processions, and reserved dining at heritage hillside pavilions overlooking the Mahaweli River.")
                            .locationName("Kandy Sacred City, Central Province")
                            .latitude(7.2936)
                            .longitude(80.6413)
                            .displayOrder(3)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.Destination.builder()
                            .slug("galle")
                            .name("Galle")
                            .region("south")
                            .regionLabel("Southern Coast")
                            .tag("Dutch Fort · Southern Coast")
                            .sub("Colonial fort walls meeting tropical ocean")
                            .badgeText("Villa Hub")
                            .badgeIcon("💎")
                            .isLarge(false)
                            .imageUrl("https://images.unsplash.com/photo-1552465011-b4e21bf6e79a?w=800&q=80")
                            .galleryImages("https://images.unsplash.com/photo-1552465011-b4e21bf6e79a?w=1200&q=80,https://images.unsplash.com/photo-1544551763-46a013bb70d5?w=1200&q=80")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=V3sD1XlV7wQ")
                            .overview("A living 17th-century UNESCO World Heritage bastion where Portuguese and Dutch colonial architecture blends with tropical seaside vibrancy. Cobblestone alleyways feature designer boutiques, historic spice courtyards, artisan jewellers, and sunset ramparts where waves crash against coral battlements.")
                            .bestMonths("November – April (Glorious coastal sunshine)")
                            .recommendedDuration("Half Day or Sunset Evening")
                            .distanceFromVilla("8 km (~12 mins from Ominiyet Villa!)")
                            .ticketInfo("Free entry to Galle Fort ramparts, streets, and lighthouse promenade. Small entry fee ($5 USD) for the National Maritime Museum and Dutch Reformed Church preservation.")
                            .dressCode("Casual chic, linen shirts, sun dresses, comfortable walking sandals or sneakers for cobblestone streets.")
                            .packingTips("Sunglasses, sunhat, credit cards for boutique shopping, camera for magical golden-hour rampart sunsets.")
                            .highlights("Sunset stroll on the Dutch Ramparts & Flag Rock cliff diving, Iconic 1938 Galle Lighthouse, Pedlar Street cafes & artisan Ceylon gem boutiques, Dutch Hospital ocean-terrace dining.")
                            .villaExperience("Located right on our doorstep! Ominiyet Villa provides complimentary luxury tuk-tuk and chauffeur drop-offs, curated walking guides, and VIP dinner reservations at the finest seaside tables.")
                            .locationName("Galle Dutch Fort, Southern Province")
                            .latitude(6.0270)
                            .longitude(80.2170)
                            .displayOrder(4)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.Destination.builder()
                            .slug("mirissa")
                            .name("Mirissa")
                            .region("south")
                            .regionLabel("Southern Coast")
                            .tag("Beach · Whale Watching")
                            .sub("Blue whale sightings & golden sands")
                            .badgeText("Trending")
                            .badgeIcon("⚡")
                            .isLarge(false)
                            .imageUrl("https://images.unsplash.com/photo-1507525428034-b723cf961d3e?w=800&q=80")
                            .galleryImages("https://images.unsplash.com/photo-1507525428034-b723cf961d3e?w=1200&q=80,https://images.unsplash.com/photo-1568430462989-44163eb1752f?w=1200&q=80")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=1F8q2gGzB9o")
                            .overview("World-renowned as one of the premier ocean frontiers for sighting the planet's largest living mammal—the mighty Blue Whale. Mirissa also boasts a crescent golden-sand beach, swaying palms atop Coconut Tree Hill, secret snorkeling coves, and lively beachside seafood grills.")
                            .bestMonths("November – April (Peak Blue Whale Season)")
                            .recommendedDuration("Morning Excursion (6:00 AM – 12:00 PM)")
                            .distanceFromVilla("28 km (~30 mins along Southern Coast)")
                            .ticketInfo("Eco-certified whale watching catamaran safaris range from $65 to $90 USD per person. Includes marine conservation permits and safety equipment.")
                            .dressCode("Beachwear, swimsuits with light UV cover-ups, waterproof sandals.")
                            .packingTips("Motion sickness prevention if susceptible, waterproof dry-bag for phones, polarized sunglasses to cut ocean glare, reef-safe sunscreen.")
                            .highlights("Blue Whale & Sperm Whale oceanic encounters, Spinner dolphin pods jumping in boat wakes, Sunrise photography at Coconut Tree Hill, Sunset cocktails at Secret Beach.")
                            .villaExperience("Early 5:45 AM private transfer, pre-booked premium upper-deck seating on reputable marine-biologist staffed yachts, and fresh breakfast boxes prepared by our villa chef.")
                            .locationName("Mirissa Bay & Coastline, Matara")
                            .latitude(5.9496)
                            .longitude(80.4550)
                            .displayOrder(5)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.Destination.builder()
                            .slug("yala")
                            .name("Yala National Park")
                            .region("wildlife")
                            .regionLabel("Wildlife & Safaris")
                            .tag("Wildlife · Safari")
                            .sub("World's highest leopard density")
                            .badgeText("Must-Visit")
                            .badgeIcon("🐆")
                            .isLarge(false)
                            .imageUrl("https://images.unsplash.com/photo-1557050543-4d5f4e07ef46?w=800&q=80")
                            .galleryImages("https://images.unsplash.com/photo-1557050543-4d5f4e07ef46?w=1200&q=80,https://images.unsplash.com/photo-1534188753412-3e26d0d618d6?w=1200&q=80")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=u3O7F1eM7cM")
                            .overview("Sri Lanka's flagship wildlife sanctuary encompasses nearly 1,000 square kilometers of thorny scrublands, lagoons, and granite monoliths touching the roaring Indian Ocean. Block 1 holds the highest documented density of leopards in the world, alongside wild elephants, sloth bears, and crocodiles.")
                            .bestMonths("February – October (Waterholes draw high animal concentrations)")
                            .recommendedDuration("Full Day (Early Dawn 5:30 AM or Sunset Safari)")
                            .distanceFromVilla("140 km (~2 hrs via Southern Expressway)")
                            .ticketInfo("Wildlife Conservation Department ticket fees: ~$45 – $75 USD per adult foreigner including entry permit, government tracker, and vehicle tax.")
                            .dressCode("Neutral earthy tones (khaki, beige, olive; avoid bright red/neon colors). A lightweight windproof jacket is recommended for cool early morning open-top jeep drives.")
                            .packingTips("Telephoto camera lens, high-power binoculars, dust scarf/bandana, sunglasses, and wet wipes.")
                            .highlights("Panthera pardus kotiya (Sri Lankan Leopard) tracking, Elephant herds bathing in freshwater tanks, Sloth bears foraging in Palu season, Mugger and saltwater crocodiles.")
                            .villaExperience("Private modified luxury 4x4 safari jeep with cushioned captain seats, veteran master tracker, chilled king coconut water, gourmet lunch hamper, and roundtrip villa transfer.")
                            .locationName("Yala National Park (Block 1), Ruhuna")
                            .latitude(6.3703)
                            .longitude(81.5176)
                            .displayOrder(6)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.Destination.builder()
                            .slug("nuwara-eliya")
                            .name("Nuwara Eliya")
                            .region("hills")
                            .regionLabel("Hill Country")
                            .tag("Tea Country · Cool Climate")
                            .sub("The \"Little England\" of Sri Lanka")
                            .badgeText("Highlands")
                            .badgeIcon("☕")
                            .isLarge(false)
                            .imageUrl("https://images.unsplash.com/photo-1544735716-392fe2489ffa?w=800&q=80")
                            .galleryImages("https://images.unsplash.com/photo-1544735716-392fe2489ffa?w=1200&q=80,https://images.unsplash.com/photo-1546853020-ca4909aef454?w=1200&q=80")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=p4vA4Y0C-Jg")
                            .overview("Perched at 1,868 meters elevation beneath Sri Lanka's tallest peak (Pidurutalagala), Nuwara Eliya is famed for its cool highland climate, manicured golf courses, colonial country manors, and miles of neat emerald tea estates producing the world's most prized Orange Pekoe Ceylon tea.")
                            .bestMonths("February – May (Sunny, dry mountain weather)")
                            .recommendedDuration("Full Day or 2 Days / 1 Night")
                            .distanceFromVilla("215 km (~4.5 hrs scenic drive)")
                            .ticketInfo("Pedro or Damro Ceylon Tea Factory tasting tour: $5 – $8 USD. Victoria Park entry: $2 USD. Hakgala Botanical Gardens: $10 USD.")
                            .dressCode("Warm clothing! Temperatures typically hover between 12°C and 18°C. Bring a warm sweater, light down jacket, jeans, and closed shoes.")
                            .packingTips("Fleece jacket, umbrella for mist showers, moisturizer/lip balm for crisp mountain air.")
                            .highlights("Pedro Tea Estate factory processing & tea tasting, Grand Hotel Victorian High Tea, Lake Gregory paddle boats, Hakgala sub-tropical rose gardens.")
                            .villaExperience("Private chauffeured mountain transport, high-tea table reservations at the historic Grand Hotel, and curated purchases of authentic single-estate artisan Ceylon teas.")
                            .locationName("Nuwara Eliya Hill Station, Central Highlands")
                            .latitude(6.9497)
                            .longitude(80.7891)
                            .displayOrder(7)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.Destination.builder()
                            .slug("trincomalee")
                            .name("Trincomalee")
                            .region("east")
                            .regionLabel("East Coast · Diving")
                            .tag("East Coast · Diving")
                            .sub("Crystal-clear bays & coral reefs")
                            .badgeText("Rising Star")
                            .badgeIcon("★")
                            .isLarge(false)
                            .imageUrl("https://images.unsplash.com/photo-1544551763-46a013bb70d5?w=800&q=80")
                            .galleryImages("https://images.unsplash.com/photo-1544551763-46a013bb70d5?w=1200&q=80,https://images.unsplash.com/photo-1507525428034-b723cf961d3e?w=1200&q=80")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=5VjWl-p4Yc4")
                            .overview("Home to one of the world's finest natural deepwater harbors, Trincomalee features powdery white sands, turquoise waters, and vibrant marine life at Pigeon Island National Park. Perched on a cliff 100 meters above the sea is the ancient Koneswaram Hindu temple overlooking Swami Rock.")
                            .bestMonths("May – October (Prime season when east coast seas are crystal flat)")
                            .recommendedDuration("2 Days / 1 Night or Multi-Day Package")
                            .distanceFromVilla("360 km (Cross-island luxury expedition)")
                            .ticketInfo("Pigeon Island National Park marine permit: ~$30 USD per foreigner. Boat hire for Pigeon Island: ~$35 USD per boat.")
                            .dressCode("Beachwear and snorkeling gear for Pigeon Island. Conservative attire (shoulders and knees covered) for Koneswaram Kovil.")
                            .packingTips("Snorkel and mask, reef-safe sunscreen, underwater camera or GoPro, light cotton clothing.")
                            .highlights("Snorkeling with harmless blacktip reef sharks and sea turtles at Pigeon Island, Koneswaram Kovil clifftop temple, Nilaveli Beach relaxation, Marble Beach turquoise cove.")
                            .villaExperience("Full-service cross-island private excursion package with private chauffeur, luxury boutique east coast partner stay, and certified PADI dive master guide.")
                            .locationName("Trincomalee & Nilaveli, Eastern Province")
                            .latitude(8.5874)
                            .longitude(81.2152)
                            .displayOrder(8)
                            .isActive(true)
                            .build()
            );
            destinationRepository.saveAll(initialDestinations);
            log.info("DataInitializer: seeded {} initial destinations with foreigner travel guides.", initialDestinations.size());
        }
    }

    private void seedUnmissableSpots() {
        if (unmissableSpotRepository.count() == 0) {
            List<com.ominiyet.system.entity.content.UnmissableSpot> initialSpots = List.of(
                    com.ominiyet.system.entity.content.UnmissableSpot.builder()
                            .spotNumber("01")
                            .tag("Most Instagrammed 2026")
                            .title("Sigiriya Rock")
                            .sub("Climb the ancient palace in the sky at sunrise — the view over the jungle is unreal.")
                            .imageUrl("https://images.unsplash.com/photo-1588592886965-11f85ca4cc05?w=800&q=80")
                            .badgeText("UNESCO")
                            .badgeColor("green")
                            .link("/destinations/sigiriya")
                            .destinationSlug("sigiriya")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=kYJvE22gU9s")
                            .displayOrder(1)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.UnmissableSpot.builder()
                            .spotNumber("02")
                            .tag("Best Train Journey on Earth")
                            .title("Ella & Hill Country")
                            .sub("Tea estates, waterfalls, and the legendary Nine Arches bridge at golden hour.")
                            .imageUrl("https://images.unsplash.com/photo-1546853020-ca4909aef454?w=800&q=80")
                            .badgeText("Trending")
                            .badgeColor("amber")
                            .link("/destinations/ella")
                            .destinationSlug("ella")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=gT8Z0yP9e7k")
                            .displayOrder(2)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.UnmissableSpot.builder()
                            .spotNumber("03")
                            .tag("Best Wildlife Destination")
                            .title("Yala National Park")
                            .sub("Leopards draped over rocks, elephants at the waterhole, wild buffaloes at dusk.")
                            .imageUrl("https://images.unsplash.com/photo-1557050543-4d5f4e07ef46?w=800&q=80")
                            .badgeText("Top Safari")
                            .badgeColor("orange")
                            .link("/destinations/yala")
                            .destinationSlug("yala")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=u3O7F1eM7cM")
                            .displayOrder(3)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.UnmissableSpot.builder()
                            .spotNumber("04")
                            .tag("Best Colonial Heritage")
                            .title("Galle Fort")
                            .sub("Walk the Dutch ramparts at sunset, boutique cafés, and the Indian Ocean sprawling below.")
                            .imageUrl("https://images.unsplash.com/photo-1552465011-b4e21bf6e79a?w=800&q=80")
                            .badgeText("UNESCO")
                            .badgeColor("green")
                            .link("/destinations/galle")
                            .destinationSlug("galle")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=sO-oI3J3c-k")
                            .displayOrder(4)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.UnmissableSpot.builder()
                            .spotNumber("05")
                            .tag("Best Ocean Experience")
                            .title("Mirissa")
                            .sub("Spot the world's largest animal — blue whales — just hours from shore.")
                            .imageUrl("https://images.unsplash.com/photo-1507525428034-b723cf961d3e?w=800&q=80")
                            .badgeText("Whale Season")
                            .badgeColor("teal")
                            .link("/destinations/mirissa")
                            .destinationSlug("mirissa")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=T3sOqR2f54A")
                            .displayOrder(5)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.UnmissableSpot.builder()
                            .spotNumber("06")
                            .tag("2026 Breakout Destination")
                            .title("Jaffna North")
                            .sub("Tamil culture, ancient Hindu temples, and a coastline barely touched by tourists.")
                            .imageUrl("https://images.unsplash.com/photo-1620619767323-b95a89183081?w=800&q=80")
                            .badgeText("New 2026")
                            .badgeColor("amber")
                            .link("/destinations")
                            .destinationSlug("jaffna")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=fXpW9p1q-wI")
                            .displayOrder(6)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.UnmissableSpot.builder()
                            .spotNumber("07")
                            .tag("Little England of Ceylon")
                            .title("Nuwara Eliya")
                            .sub("Cascading waterfalls, colonial tea bungalows, and misty mountain trails.")
                            .imageUrl("https://images.unsplash.com/photo-1544735716-392fe2489ffa?w=800&q=80")
                            .badgeText("Scenic")
                            .badgeColor("amber")
                            .link("/destinations/nuwara-eliya")
                            .destinationSlug("nuwara-eliya")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=3u_sH4bUq7M")
                            .displayOrder(7)
                            .isActive(true)
                            .build()
            );
            unmissableSpotRepository.saveAll(initialSpots);
            log.info("DataInitializer: seeded {} initial Unmissable Spots.", initialSpots.size());
        }
    }

    private void seedExperiences() {
        if (experienceRepository.count() == 0) {
            List<com.ominiyet.system.entity.content.Experience> initial = List.of(
                    com.ominiyet.system.entity.content.Experience.builder()
                            .slug("wildlife-safari")
                            .icon("🦁")
                            .title("Wildlife Safari")
                            .description("Leopards, elephants, and sloth bears in Yala, Udawalawe, and Minneriya national parks.")
                            .badge("8 safari packages available")
                            .imageUrl("https://images.unsplash.com/photo-1557050543-4d5f4e07ef46?w=600&q=80")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=u3O7F1eM7cM")
                            .details("Sri Lanka ranks among the greatest wildlife hotspots in Asia. Yala boasts the highest leopard density in the world, while Udawalawe and Minneriya offer guaranteed encounters with hundreds of wild Asian elephants.")
                            .targetLink("/activities?category=wildlife")
                            .displayOrder(1)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.Experience.builder()
                            .slug("scenic-train-journeys")
                            .icon("🚂")
                            .title("Scenic Train Journeys")
                            .description("The Kandy to Ella railway — voted one of the world's most beautiful train rides.")
                            .badge("Included in 6 packages")
                            .imageUrl("https://images.unsplash.com/photo-1546853020-ca4909aef454?w=600&q=80")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=gT8Z0yP9e7k")
                            .details("Glide through clouds, cascading waterfalls, and emerald Ceylon tea slopes on vintage blue and red trains. Ominiyet Villa arranges reserved 1st class observation carriages.")
                            .targetLink("/activities?category=train")
                            .displayOrder(2)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.Experience.builder()
                            .slug("whale-watching")
                            .icon("🐋")
                            .title("Whale Watching")
                            .description("Blue whales and spinner dolphins off Mirissa and Trincomalee coasts.")
                            .badge("Best: Nov – Apr")
                            .imageUrl("https://images.unsplash.com/photo-1568430462989-44163eb1752f?w=600&q=80")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=T3sOqR2f54A")
                            .details("The deep submarine trench south of Mirissa brings blue whales, sperm whales, and pods of playful spinner dolphins within a 30-minute cruise from shore.")
                            .targetLink("/activities?category=whales")
                            .displayOrder(3)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.Experience.builder()
                            .slug("cultural-heritage-tours")
                            .icon("🏛️")
                            .title("Cultural Heritage Tours")
                            .description("Eight UNESCO World Heritage Sites including Sigiriya, Polonnaruwa, and the Sacred City of Kandy.")
                            .badge("8 UNESCO sites on island")
                            .imageUrl("https://images.unsplash.com/photo-1588592886965-11f85ca4cc05?w=600&q=80")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=kYJvE22gU9s")
                            .details("Walk in the footsteps of ancient kings through 2,500 years of recorded Buddhist civilization, monumental brick stupas, and royal cave sanctuaries.")
                            .targetLink("/activities?category=culture")
                            .displayOrder(4)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.Experience.builder()
                            .slug("surfing-water-sports")
                            .icon("🏄")
                            .title("Surfing & Water Sports")
                            .description("Arugam Bay ranks among Asia's best surf spots — plus kite surfing, diving, and snorkelling.")
                            .badge("Best surf: May – Sep")
                            .imageUrl("https://images.unsplash.com/photo-1502680390469-be75c86b636f?w=600&q=80")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=7X8iX3lHq7o")
                            .details("From gentle rolling sandbreaks in Weligama for beginners to legendary right-hand point breaks in Arugam Bay and world-class kite-surfing lagoons in Kalpitiya.")
                            .targetLink("/activities?category=surfing")
                            .displayOrder(5)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.Experience.builder()
                            .slug("tea-plantation-walks")
                            .icon("🍵")
                            .title("Tea Plantation Walks")
                            .description("Walk through emerald tea fields, visit factory tours, and savour Ceylon tea straight from the source.")
                            .badge("Available year-round")
                            .imageUrl("https://images.unsplash.com/photo-1544735716-392fe2489ffa?w=600&q=80")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=3u_sH4bUq7M")
                            .details("Experience the heart of Ceylon tea. Stroll through manicured highlands, observe orthodox artisanal rolling and drying, and enjoy private tasting masterclasses.")
                            .targetLink("/activities?category=tea")
                            .displayOrder(6)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.Experience.builder()
                            .slug("beach-island-escapes")
                            .icon("🏖️")
                            .title("Beach & Island Escapes")
                            .description("From Unawatuna to Nilaveli — Sri Lanka has 1,600 km of coastline with something for everyone.")
                            .badge("12 beaches in our packages")
                            .imageUrl("https://images.unsplash.com/photo-1544551763-46a013bb70d5?w=600&q=80")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=5VjWl-p4Yc4")
                            .details("Golden sands, crystalline calm lagoons, secret coves, and beach club sunsets along the south and east coastlines.")
                            .targetLink("/activities?category=beach")
                            .displayOrder(7)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.Experience.builder()
                            .slug("food-cooking-tours")
                            .icon("🍛")
                            .title("Food & Cooking Tours")
                            .description("Spice garden visits, street food walks in Colombo, and hands-on cooking classes with local families.")
                            .badge("4 culinary experiences")
                            .imageUrl("https://images.unsplash.com/photo-1555396273-367ea4eb4db5?w=600&q=80")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=8K2s3uN9p1A")
                            .details("Dive into true Sri Lankan culinary culture: fragrant Ceylon cinnamon, slow-simmered coconut curries, hoppers, kottu roti, and organic village farm lunches.")
                            .targetLink("/activities?category=food")
                            .displayOrder(8)
                            .isActive(true)
                            .build()
            );
            experienceRepository.saveAll(initial);
            log.info("DataInitializer: seeded {} initial Experiences.", initial.size());
        }
    }

    private void seedIslandEvents() {
        if (islandEventRepository.count() == 0) {
            List<com.ominiyet.system.entity.content.IslandEvent> initial = List.of(
                    com.ominiyet.system.entity.content.IslandEvent.builder()
                            .slug("kandy-esala-perahera")
                            .title("Kandy Esala Perahera")
                            .dateText("July — August 2026")
                            .badgeText("Upcoming")
                            .icon("🕯️")
                            .description("The grandest pageant in Asia — elephants adorned in golden regalia, fire dancers, and sacred tooth relic processions through Kandy's streets for 10 nights.")
                            .location("Kandy · 10 Nights")
                            .imageUrl("https://images.unsplash.com/photo-1588592886965-11f85ca4cc05?w=800&q=80")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=kYJvE22gU9s")
                            .details("Celebrated annually in honor of the Sacred Tooth Relic of the Buddha. Features whip crackers, fire twirlers, and hundreds of Kandyan drummers in traditional silk regalia.")
                            .displayOrder(1)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.IslandEvent.builder()
                            .slug("poya-day-celebrations")
                            .title("Poya Day Celebrations")
                            .dateText("Every Poya Full Moon")
                            .badgeText("Monthly")
                            .icon("🌕")
                            .description("Monthly full moon day is a national holiday. Temples across the island light up with offerings, white-clad devotees, and incense. A deeply spiritual experience for visitors.")
                            .location("Island-wide · Monthly")
                            .imageUrl("https://images.unsplash.com/photo-1586861635167-e5223aadc9fe?w=800&q=80")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=kYJvE22gU9s")
                            .details("On Poya days, meat and alcohol sales are prohibited across the country. Foreigners are warmly invited to visit temples wearing modest white clothing.")
                            .displayOrder(2)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.IslandEvent.builder()
                            .slug("arugam-bay-surf-classic")
                            .title("Arugam Bay Surf Classic")
                            .dateText("March 2026")
                            .badgeText("Annual")
                            .icon("🌊")
                            .description("Top surfers from 30+ countries descend on Sri Lanka's east coast for the annual surf competition at one of Asia's premier breaks.")
                            .location("Arugam Bay")
                            .imageUrl("https://images.unsplash.com/photo-1502680390469-be75c86b636f?w=800&q=80")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=7X8iX3lHq7o")
                            .details("A thrilling international sporting spectacle coupled with beachfront reggae parties, organic cafes, and tropical vibes.")
                            .displayOrder(3)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.IslandEvent.builder()
                            .slug("sinhala-tamil-new-year")
                            .title("Sinhala & Tamil New Year")
                            .dateText("April 2026")
                            .badgeText("National Holiday")
                            .icon("🎆")
                            .description("The island's biggest cultural holiday — traditional games, oil lamps, kiribath (milk rice), and joyful street festivities marking the astronomical new year.")
                            .location("Island-wide")
                            .imageUrl("https://images.unsplash.com/photo-1555396273-367ea4eb4db5?w=800&q=80")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=8K2s3uN9p1A")
                            .details("Marking the sun's transition into Aries. Guests staying at Ominiyet Villa are treated to special traditional festive breakfast tables with homemade sweetmeats.")
                            .displayOrder(4)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.IslandEvent.builder()
                            .slug("minneriya-elephant-gathering")
                            .title("Minneriya Elephant Gathering")
                            .dateText("August 2026")
                            .badgeText("Peak Wildlife")
                            .icon("🐘")
                            .description("The largest wild elephant gathering on Earth — 300+ elephants converge at Minneriya tank. A natural spectacle that rivals the Serengeti migration.")
                            .location("Minneriya · Aug - Sep")
                            .imageUrl("https://images.unsplash.com/photo-1557050543-4d5f4e07ef46?w=800&q=80")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=u3O7F1eM7cM")
                            .details("During the dry season, receding waters expose lush green grass beds that draw matriarch-led wild herds from all across the North Central Province.")
                            .displayOrder(5)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.IslandEvent.builder()
                            .slug("duruthu-perahera")
                            .title("Duruthu Perahera")
                            .dateText("January 2026")
                            .badgeText("Heritage")
                            .icon("🎭")
                            .description("Kelaniya Temple hosts a spectacular procession commemorating the Buddha's first visit to Sri Lanka — a deeply moving and photogenic event.")
                            .location("Kelaniya")
                            .imageUrl("https://images.unsplash.com/photo-1588592886965-11f85ca4cc05?w=800&q=80")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=kYJvE22gU9s")
                            .details("A vivid night procession just 20 minutes from Colombo featuring illuminated tusker elephants, acrobatic flag bearers, and indigenous drummers.")
                            .displayOrder(6)
                            .isActive(true)
                            .build()
            );
            islandEventRepository.saveAll(initial);
            log.info("DataInitializer: seeded {} initial Island Events.", initial.size());
        }
    }

    private void seedTourPackages() {
        if (tourPackageRepository.count() == 0) {
            List<com.ominiyet.system.entity.content.TourPackage> initial = List.of(
                    com.ominiyet.system.entity.content.TourPackage.builder()
                            .slug("cultural-triangle-hill-country")
                            .title("Cultural Triangle & Hill Country Explorer")
                            .category("cultural")
                            .badgeText("★ Bestseller")
                            .badgeColor("amber")
                            .imageUrl("https://images.unsplash.com/photo-1588592886965-11f85ca4cc05?w=800&q=80")
                            .meta("📅 7D / 6N · 👥 2–12 Pax · 🚗 Private")
                            .inclusions("🏨 Hotel, 🍳 Breakfast, 🧭 Guide, 🎟️ Entrances")
                            .description("Sigiriya Rock, Dambulla Cave Temple, Kandy Temple of the Tooth, scenic train to Ella — the quintessential Sri Lanka journey.")
                            .price("$680")
                            .pricePer("/ person")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=kYJvE22gU9s")
                            .itineraryDetails("Day 1: Airport to Sigiriya. Day 2: Sigiriya Rock fortress at dawn, Minneriya safari. Day 3: Dambulla Cave temple to Kandy. Day 4: Temple of the Tooth & Botanical Gardens. Day 5: 1st Class scenic train to Ella. Day 6: Little Adam's Peak & Nine Arches Bridge. Day 7: Return via Colombo.")
                            .displayOrder(1)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.TourPackage.builder()
                            .slug("southern-coast-whale-safari")
                            .title("Southern Coast & Whale Safari")
                            .category("beach")
                            .badgeText("Popular")
                            .badgeColor("teal")
                            .imageUrl("https://images.unsplash.com/photo-1507525428034-b723cf961d3e?w=800&q=80")
                            .meta("📅 5D / 4N · 👥 2–8 Pax · 🐋 Whale Watch")
                            .inclusions("🏨 Hotel, 🍳 Breakfast, 🚗 Vehicle, 🐋 Whale")
                            .description("Galle Fort, Unawatuna, Mirissa whale watching, and Yala National Park — a perfect south-coast loop.")
                            .price("$495")
                            .pricePer("/ person")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=T3sOqR2f54A")
                            .itineraryDetails("Day 1: Transfer to Galle Fort boutique stay. Day 2: Dutch Fort walking tour & Unawatuna beach sunset. Day 3: Mirissa Blue Whale expedition & Coconut Tree Hill. Day 4: Full Day Yala National Park leopard jeep safari. Day 5: Scenic coastal expressway return.")
                            .displayOrder(2)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.TourPackage.builder()
                            .slug("romantic-sri-lanka-honeymoon")
                            .title("Romantic Sri Lanka Honeymoon")
                            .category("honeymoon")
                            .badgeText("Honeymoon")
                            .badgeColor("teal")
                            .imageUrl("https://images.unsplash.com/photo-1582719478250-c89cae4dc85b?w=800&q=80")
                            .meta("📅 6D / 5N · 👥 Couples Only · 💆 Spa Incl.")
                            .inclusions("🏨 Boutique, 🕯️ Candle Dinner, 💆 Spa, 🚗 Luxury")
                            .description("Beach villas, couple's spa rituals, sunset boat rides, and private beach dinners — crafted for two.")
                            .price("$820")
                            .pricePer("/ couple")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=5VjWl-p4Yc4")
                            .itineraryDetails("Day 1: Private luxury Mercedes transfer to beachfront pool villa. Day 2: Ayurveda wellness rituals & sunset catamaran cruise. Day 3: Candlelit five-course seafood dinner under coconut palms. Day 4: Ella cloud forest helicopter or luxury train tour. Day 5: Private beach leisure & couple massage. Day 6: Departure.")
                            .displayOrder(3)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.TourPackage.builder()
                            .slug("yala-udawalawe-wildlife-safari")
                            .title("Yala & Udawalawe Wildlife Safari")
                            .category("wildlife")
                            .badgeText("Wildlife")
                            .badgeColor("blue")
                            .imageUrl("https://images.unsplash.com/photo-1557050543-4d5f4e07ef46?w=800&q=80")
                            .meta("📅 4D / 3N · 👥 2–6 Pax · 🦁 Safari Incl.")
                            .inclusions("🏕️ Safari Lodge, 🍽️ Full Board, 🚙 Jeep, 🐘 Elephant")
                            .description("Yala's leopards, Udawalawe's elephant herds, and Bundala's flamingos — three parks in four days.")
                            .price("$420")
                            .pricePer("/ person")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=u3O7F1eM7cM")
                            .itineraryDetails("Day 1: Arrival at luxury safari tented camp. Evening game drive. Day 2: Dawn Block 1 Yala leopard tracking + sunset lagoon birding. Day 3: Udawalawe open savanna elephant drive & Elephant Transit Home milk feeding. Day 4: Bundala UNESCO biosphere reserve & transfer.")
                            .displayOrder(4)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.TourPackage.builder()
                            .slug("complete-sri-lanka-grand-tour")
                            .title("Complete Sri Lanka Grand Tour")
                            .category("cultural")
                            .badgeText("Grand Tour")
                            .badgeColor("amber")
                            .imageUrl("https://images.unsplash.com/photo-1546853020-ca4909aef454?w=800&q=80")
                            .meta("📅 10D / 9N · 👥 2–10 Pax · ⭐ Premium")
                            .inclusions("🏨 Hotel, 🍽️ Half Board, ✈️ Transfers, 🧭 Guide")
                            .description("North to south, ancient to modern — Anuradhapura, Sigiriya, Kandy, Ella, Yala, and Galle in one epic loop.")
                            .price("$1,150")
                            .pricePer("/ person")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=gT8Z0yP9e7k")
                            .itineraryDetails("Comprehensive all-island expedition with English-speaking national tourist guide, 4-star and boutique heritage accommodation, all site entrance permits included.")
                            .displayOrder(5)
                            .isActive(true)
                            .build(),

                    com.ominiyet.system.entity.content.TourPackage.builder()
                            .slug("jaffna-north-discovery")
                            .title("Jaffna & North Sri Lanka Discovery")
                            .category("adventure")
                            .badgeText("New 2026")
                            .badgeColor("blue")
                            .imageUrl("https://images.unsplash.com/photo-1586861635167-e5223aadc9fe?w=800&q=80")
                            .meta("📅 3D / 2N · 👥 2–8 Pax · 🏛️ Heritage")
                            .inclusions("🏨 Boutique, 🍳 Breakfast, 🚗 Vehicle, 🏛️ Temples")
                            .description("Singled out by Travel + Leisure 2026 — Jaffna's unique Tamil culture, ancient temples, and untouched coastline.")
                            .price("$310")
                            .pricePer("/ person")
                            .youtubeVideoUrl("https://www.youtube.com/watch?v=fXpW9p1q-wI")
                            .itineraryDetails("Day 1: Express train/transfer to Jaffna. Nallur Kandaswamy Kovil. Day 2: Delft Island wild horses, Portuguese ruins & Casuarina Beach. Day 3: Jaffna Fort, Rio Ice Cream & return.")
                            .displayOrder(6)
                            .isActive(true)
                            .build()
            );
            tourPackageRepository.saveAll(initial);
            log.info("DataInitializer: seeded {} initial Tour Packages.", initial.size());
        }
    }

    private void seedMonthSeasons() {
        if (monthSeasonRepository.count() == 0) {
            List<com.ominiyet.system.entity.content.MonthSeason> initial = List.of(
                    com.ominiyet.system.entity.content.MonthSeason.builder()
                            .monthCode("JAN").monthName("January").iconType("sun").temp("28°C").rain("Low rain").status("best").badge("BEST")
                            .climateGuide("Peak season for west and southern beaches (Galle, Mirissa, Bentota) and the Cultural Triangle. Calm seas and crisp dry sunshine.")
                            .displayOrder(1).isActive(true).build(),

                    com.ominiyet.system.entity.content.MonthSeason.builder()
                            .monthCode("FEB").monthName("February").iconType("sun").temp("29°C").rain("Low rain").status("best").badge("BEST")
                            .climateGuide("One of the driest and sunniest months island-wide. Prime conditions for hiking Adam's Peak, blue whale watching in Mirissa, and Yala safaris.")
                            .displayOrder(2).isActive(true).build(),

                    com.ominiyet.system.entity.content.MonthSeason.builder()
                            .monthCode("MAR").monthName("March").iconType("sun").temp("30°C").rain("Light rain").status("good").badge("GOOD")
                            .climateGuide("Warm sunshine across the island with pleasant evening breezes. Excellent wildlife game drives and calm beach breaks.")
                            .displayOrder(3).isActive(true).build(),

                    com.ominiyet.system.entity.content.MonthSeason.builder()
                            .monthCode("APR").monthName("April").iconType("cloud-sun-rain").temp("31°C").rain("Some rain").status("average")
                            .climateGuide("Warmest month of the year. Traditional New Year festive season. Occasional late afternoon tropical showers.")
                            .displayOrder(4).isActive(true).build(),

                    com.ominiyet.system.entity.content.MonthSeason.builder()
                            .monthCode("MAY").monthName("May").iconType("cloud-rain").temp("29°C").rain("Wet season").status("average")
                            .climateGuide("Southwest monsoon begins affecting the southwest coast. In contrast, the East Coast (Trincomalee, Passikudah, Arugam Bay) enters its sunniest, driest season.")
                            .displayOrder(5).isActive(true).build(),

                    com.ominiyet.system.entity.content.MonthSeason.builder()
                            .monthCode("JUN").monthName("June").iconType("cloud-rain").temp("28°C").rain("Wet season").status("average")
                            .climateGuide("Prime surfing season at Arugam Bay and world-class diving at Pigeon Island on the East Coast.")
                            .displayOrder(6).isActive(true).build(),

                    com.ominiyet.system.entity.content.MonthSeason.builder()
                            .monthCode("JUL").monthName("July").iconType("cloud-sun").temp("28°C").rain("East coast dry").status("good").badge("EAST")
                            .climateGuide("The Cultural Triangle and Eastern shores enjoy glorious blue skies. The Minneriya Elephant Gathering starts gathering momentum.")
                            .displayOrder(7).isActive(true).build(),

                    com.ominiyet.system.entity.content.MonthSeason.builder()
                            .monthCode("AUG").monthName("August").iconType("cloud-sun").temp("28°C").rain("East coast dry").status("good").badge("EAST")
                            .climateGuide("Spectacular month for Kandy Esala Perahera and hundreds of elephants gathering at Minneriya reservoir. Dry weather across the east and north.")
                            .displayOrder(8).isActive(true).build(),

                    com.ominiyet.system.entity.content.MonthSeason.builder()
                            .monthCode("SEP").monthName("September").iconType("cloud-sun").temp("28°C").rain("Easing off").status("good").badge("GOOD")
                            .climateGuide("Great shoulder month with fewer crowds, warm temperatures, and quiet beaches before the northeast monsoon.")
                            .displayOrder(9).isActive(true).build(),

                    com.ominiyet.system.entity.content.MonthSeason.builder()
                            .monthCode("OCT").monthName("October").iconType("cloud-sun-rain").temp("28°C").rain("Inter-monsoon").status("average")
                            .climateGuide("Inter-monsoon period with passing afternoon rain showers. Lush green landscapes and lower boutique hotel rates.")
                            .displayOrder(10).isActive(true).build(),

                    com.ominiyet.system.entity.content.MonthSeason.builder()
                            .monthCode("NOV").monthName("November").iconType("sun").temp("28°C").rain("South dry").status("best").badge("BEST")
                            .climateGuide("The southern coast welcomes clear sunny skies, starting the prime winter sun escape season in Galle and Mirissa.")
                            .displayOrder(11).isActive(true).build(),

                    com.ominiyet.system.entity.content.MonthSeason.builder()
                            .monthCode("DEC").monthName("December").iconType("sun").temp("27°C").rain("Low rain").status("best").badge("BEST")
                            .climateGuide("Festive holiday paradise. Warm turquoise waters, vibrant nightlife along southern beach clubs, and peak whale sightings.")
                            .displayOrder(12).isActive(true).build()
            );
            monthSeasonRepository.saveAll(initial);
            log.info("DataInitializer: seeded {} initial Month Seasons.", initial.size());
        }
    }

    private void seedRoles() {
        SYSTEM_ROLES.forEach((name, displayName) -> {
            if (roleRepository.findByName(name).isEmpty()) {
                Role role = Role.builder()
                        .name(name)
                        .displayName(displayName)
                        .description("System role: " + displayName)
                        .isSystemRole(true)
                        .isActive(true)
                        .build();
                roleRepository.save(role);
                log.info("DataInitializer: created role '{}'", name);
            } else {
                log.debug("DataInitializer: role '{}' already exists — skipping.", name);
            }
        });
    }

    private void seedHostUser() {
        // Normalize host phone: support "+94 0714911257", "0714911257", "714911257", etc.
        String cleaned = hostPhone.trim().replaceAll("[\\s\\-\\(\\)]", "");
        String rawPhone;
        if (cleaned.startsWith("+")) {
            if (cleaned.startsWith("+940")) {
                rawPhone = "+94" + cleaned.substring(4);
            } else {
                rawPhone = cleaned;
            }
        } else {
            String nationalWithoutZero = cleaned.replaceFirst("^0+", "");
            rawPhone = hostCountryCode.trim() + nationalWithoutZero;
        }

        PhoneUtil.ParsedPhone parsed;
        try {
            parsed = phoneUtil.parseAndValidate(rawPhone);
        } catch (Exception e) {
            log.error("DataInitializer: invalid host phone '{}': {}", rawPhone, e.getMessage());
            return;
        }

        String localNumber = parsed.subscriberNumber();
        String callingCode = parsed.callingCode().replace("+", "");

        List<Role> allRoles = roleRepository.findAllByNameIn(
                List.of("HOST", "ADMIN", "USER", "MANAGER"));

        User existingHost = userRepository.findByEmail(hostEmail)
                .or(() -> userRepository.findByContactNumberAndDialCode(localNumber, callingCode))
                .orElse(null);

        if (existingHost != null) {
            boolean updated = false;
            if (!localNumber.equals(existingHost.getContactNumber()) || !callingCode.equals(existingHost.getDialCode())) {
                existingHost.setContactNumber(localNumber);
                existingHost.setDialCode(callingCode);
                existingHost.setCountryCode(parsed.countryCode());
                updated = true;
            }
            if (!existingHost.isContactVerified()) {
                existingHost.setContactVerified(true);
                updated = true;
            }
            if (!existingHost.isActive()) {
                existingHost.setActive(true);
                updated = true;
            }

            for (Role role : allRoles) {
                boolean hasRole = existingHost.getUserRoles().stream()
                        .anyMatch(ur -> ur.getRole().getName().equals(role.getName()));
                if (!hasRole) {
                    existingHost.getUserRoles().add(UserRole.builder().user(existingHost).role(role).build());
                    updated = true;
                }
            }

            if (updated) {
                userRepository.save(existingHost);
                log.info("DataInitializer: updated and verified HOST account '{}' with phone +{}{}",
                        hostEmail, callingCode, localNumber);
            } else {
                log.info("DataInitializer: HOST account '{}' (+{}{}) already exists and is up to date.",
                        hostEmail, callingCode, localNumber);
            }
            return;
        }

        User host = User.builder()
                .firstName(hostFirstName)
                .lastName(hostLastName)
                .email(hostEmail)
                .passwordHash(passwordEncoder.encode(hostPassword))
                .emailVerified(true)
                .contactNumber(localNumber)
                .dialCode(callingCode)
                .countryCode(parsed.countryCode())
                .authProvider(AuthProvider.EMAIL_PASSWORD)
                .contactVerified(true)
                .isActive(true)
                .build();

        for (Role role : allRoles) {
            UserRole userRole = UserRole.builder()
                    .user(host)
                    .role(role)
                    .build();
            host.getUserRoles().add(userRole);
        }

        userRepository.save(host);

        log.info("DataInitializer: HOST account created for {} {} ({})",
                hostFirstName, hostLastName, parsed.e164());
    }

    private void seedRegionGuides() {
        if (regionGuideRepository.count() == 0) {
            String colomboDestinations = """
                [
                  {
                    "name": "Gangaramaya Temple & Seema Malaka",
                    "category": "Sacred Buddhist Temple",
                    "image": "https://images.unsplash.com/photo-1578632767115-351597cf2477?w=1000&q=80",
                    "hours": "6:00 AM – 8:00 PM Daily",
                    "fee": "Foreigners: LKR 1,000 (~$3) · Locals: Free",
                    "duration": "1.5 – 2 Hours",
                    "bestTime": "Morning (8:00–10:00 AM) or sunset golden hour",
                    "dressCode": "Modest attire covering shoulders and knees; shoes must be removed before entering.",
                    "description": "Colombo's most celebrated Buddhist temple complex. Admire exquisite brass statues, ancient relic chambers, and the iconic Seema Malaka water pavilion designed by master architect Geoffrey Bawa floating on serene Beira Lake.",
                    "highlights": [
                      "Seema Malaka Lake Pavilion (Geoffrey Bawa architecture)",
                      "Sacred Relic Chamber & Bodhi Tree",
                      "Eclectic museum collection of historic artifacts & vintage cars"
                    ],
                    "lat": 6.9168,
                    "lng": 79.8558
                  },
                  {
                    "name": "Kelaniya Raja Maha Vihara",
                    "category": "Ancient Historical Vihara",
                    "image": "https://images.unsplash.com/photo-1620619767323-b95a89183081?w=1000&q=80",
                    "hours": "5:30 AM – 9:00 PM Daily",
                    "fee": "Free Entry (Donations welcomed)",
                    "duration": "1.5 – 2 Hours",
                    "bestTime": "Early morning or during 6:00 PM evening Puja",
                    "dressCode": "White or modest attire; respectful silence inside shrine rooms.",
                    "description": "One of the holiest shrines in Sri Lanka, revered as the sacred location visited by Lord Buddha during his third journey to the island in 500 BC. Famed worldwide for Solias Mendis' breath-taking narrative wall murals.",
                    "highlights": [
                      "Magnificent 20th-century murals by artist Solias Mendis",
                      "Gem-studded throne (Cūḷodara and Mahodara legends)",
                      "Annual Kelaniya Duruthu Perahera cultural procession (January)"
                    ],
                    "lat": 6.9535,
                    "lng": 79.9198
                  },
                  {
                    "name": "Dehiwala National Zoological Gardens",
                    "category": "Wildlife & Botanical Park",
                    "image": "https://images.unsplash.com/photo-1534188753412-3e26d0d618d6?w=1000&q=80",
                    "hours": "8:30 AM – 6:00 PM Daily",
                    "fee": "Foreigners: LKR 3,500 (~$11) · Children: LKR 1,750",
                    "duration": "2.5 – 3 Hours",
                    "bestTime": "9:00 AM – 11:30 AM before midday heat",
                    "dressCode": "Comfortable walking shoes, hat, and sunscreen recommended.",
                    "description": "Spanning 30 lush acres since 1936, Dehiwala Zoo houses over 3,000 animals including native Sri Lankan leopards, Asian elephants, sloth bears, vibrant butterfly gardens, and an expansive walk-through aviary.",
                    "highlights": [
                      "Sri Lankan Leopard & Sloth Bear conservation enclosures",
                      "Vibrant butterfly garden with endemic Ceylon birdwing species",
                      "Aquarium & reptile house featuring giant saltwater crocs"
                    ],
                    "lat": 6.8572,
                    "lng": 79.8732
                  },
                  {
                    "name": "Galle Face Green & Colombo Port City",
                    "category": "Oceanfront Promenade",
                    "image": "https://images.unsplash.com/photo-1546708973-b339540b5162?w=1000&q=80",
                    "hours": "Open 24/7 (Food stalls lively from 4:30 PM to midnight)",
                    "fee": "Free Public Access",
                    "duration": "1.5 – 2 Hours",
                    "bestTime": "Sunset 5:15 PM – 7:00 PM",
                    "description": "A mile-long coastal strip along the Indian Ocean where locals and travelers gather for kite flying, refreshing sea breezes, and mouthwatering street food like crispy Isso Vadai (prawn cakes) and fiery seafood Kottu Roti.",
                    "highlights": [
                      "Breathtaking Indian Ocean sunset vantage point",
                      "Authentic Sri Lankan street food stalls (Nana's grill & Isso Vadai)",
                      "Panoramic views of Colombo's colonial landmarks and futuristic Port City"
                    ],
                    "lat": 6.9248,
                    "lng": 79.8437
                  },
                  {
                    "name": "Jami Ul-Alfar (The Red Mosque)",
                    "category": "Architectural Landmark",
                    "image": "https://images.unsplash.com/photo-1590076212450-48e028b17b6d?w=1000&q=80",
                    "hours": "Open daily outside prayer times (9:30 AM – 11:30 AM, 2:00 PM – 3:30 PM)",
                    "fee": "Free Entry",
                    "duration": "45 Minutes",
                    "bestTime": "Late morning (10:00 AM)",
                    "dressCode": "Strict modest dress; robes provided for visitors at the entrance.",
                    "description": "Commissioned in 1908 in the bustling commercial heart of Pettah, this candy-striped Indo-Saracenic masterpiece was historically used by sailors approaching Colombo port as an unmistakable harbor beacon.",
                    "highlights": [
                      "Remarkable red-and-white pomegranate brick patterns",
                      "Centuries-old clock tower and hand-carved minarets",
                      "Steps away from Pettah's vibrant jewelry and spice markets"
                    ],
                    "lat": 6.9388,
                    "lng": 79.8517
                  }
                ]
                """.trim();

            String culturalDestinations = """
                [
                  {
                    "name": "Sigiriya Lion Rock Fortress",
                    "category": "UNESCO World Heritage Site",
                    "image": "https://images.unsplash.com/photo-1588592886965-11f85ca4cc05?w=1000&q=80",
                    "hours": "6:30 AM – 5:30 PM (Last entry at 5:00 PM)",
                    "fee": "Foreigners: $30 / LKR 9,600 · Children: $15",
                    "duration": "3 – 3.5 Hours",
                    "bestTime": "Early Morning (6:30 AM) to beat crowds & tropical heat",
                    "dressCode": "Comfortable hiking shoes, light breathable clothes, water bottle.",
                    "description": "King Kashyapa’s 5th-century palace complex perched dramatically atop a 200-meter sheer granite rock. Marvel at landscaped symmetrical water gardens, the ancient Mirror Wall covered in poetic graffiti, and world-famous Maidens of Sigiriya frescoes.",
                    "highlights": [
                      "Colossal carved stone Lion Paws gateway",
                      "5th-century celestial maiden frescoes painted in natural pigments",
                      "Breathtaking 360-degree panorama of the Central plains from the summit"
                    ],
                    "lat": 7.957,
                    "lng": 80.7603
                  },
                  {
                    "name": "Dambulla Royal Cave Temple",
                    "category": "UNESCO Cave Monastery",
                    "image": "https://images.unsplash.com/photo-1586861635167-e5223aadc9fe?w=1000&q=80",
                    "hours": "7:00 AM – 7:00 PM Daily",
                    "fee": "Foreigners: LKR 2,000 (~$6.50)",
                    "duration": "2 Hours",
                    "bestTime": "Early morning or late afternoon",
                    "dressCode": "Shoulders and knees covered; footwear deposited at entrance counter.",
                    "description": "The largest, best-preserved cave-temple complex in Sri Lanka. Five dramatic caverns cut into a massive rock outcrop, housing 153 Buddha statues and over 2,100 square meters of vivid Buddhist ceiling murals dating back over 22 centuries.",
                    "highlights": [
                      "Cavern of the Great Kings (Maharaja Viharaya) with drip-line water spring",
                      "Colossal 14-meter reclining Buddha statue carved from solid rock",
                      "Golden Temple statue and scenic staircase with troops of toque macaques"
                    ],
                    "lat": 7.8566,
                    "lng": 80.6482
                  },
                  {
                    "name": "Pidurangala Rock Sunrise Hike",
                    "category": "Adventure & Hiking Lookout",
                    "image": "https://images.unsplash.com/photo-1544735716-392fe2489ffa?w=1000&q=80",
                    "hours": "5:00 AM – 6:00 PM Daily",
                    "fee": "LKR 1,000 (~$3) at the temple gate",
                    "duration": "2 Hours round-trip",
                    "bestTime": "Dawn sunrise (start climb at 5:15 AM)",
                    "dressCode": "Temple dress required at the base temple (sarongs available); sturdy shoes for the final boulder scramble.",
                    "description": "The ultimate sunrise hiking experience in Sri Lanka. Climb through ancient forest paths and a reclining Buddha temple to reach a giant flat granite summit that looks straight across at the iconic silhouette of Sigiriya Rock Fortress.",
                    "highlights": [
                      "Unrivaled photo angle overlooking Sigiriya Lion Rock",
                      "Spectacular 360-degree dawn over mist-covered jungle canopy",
                      "Peaceful, less commercialized alternative to Sigiriya summit climb"
                    ],
                    "lat": 7.9658,
                    "lng": 80.7644
                  }
                ]
                """.trim();

            String hillDestinations = """
                [
                  {
                    "name": "Temple of the Sacred Tooth Relic (Kandy)",
                    "category": "UNESCO Sacred Site",
                    "image": "https://images.unsplash.com/photo-1596401057633-54a8fe8ef647?w=1000&q=80",
                    "hours": "5:30 AM – 8:00 PM Daily (Pujas: 5:30 AM, 9:30 AM, 6:30 PM)",
                    "fee": "Foreigners: LKR 2,000 (~$6.50)",
                    "duration": "2 Hours",
                    "bestTime": "During the traditional drum and horn Puja ceremonies",
                    "dressCode": "White or light clothing covering shoulders and knees; barefoot inside.",
                    "description": "Located in the royal palace complex of the former Kingdom of Kandy, this revered golden-roofed sanctuary enshrines the sacred tooth relic of Lord Buddha, the spiritual palladium of Sri Lankan kings for millennia.",
                    "highlights": [
                      "Golden Canopy Shrine Chamber housing the sacred casket",
                      "Traditional Kandyan drummers & temple dancers during Pujas",
                      "Audience Hall with hand-carved teak pillars of Kandyan craftsmanship"
                    ],
                    "lat": 7.2936,
                    "lng": 80.6413
                  },
                  {
                    "name": "Nine Arch Bridge (Demodara / Ella)",
                    "category": "Colonial Architectural Landmark",
                    "image": "https://images.unsplash.com/photo-1586861635167-e5223aadc9fe?w=1000&q=80",
                    "hours": "Open 24/7 (Train crossings: ~9:20 AM, 11:30 AM, 3:30 PM, 5:30 PM)",
                    "fee": "Free Public Access",
                    "duration": "1.5 – 2 Hours",
                    "bestTime": "Morning 9:00 AM when the blue express train crosses",
                    "dressCode": "Sturdy walking shoes for the jungle footpath.",
                    "description": "Also known as the 'Bridge in the Sky', this awe-inspiring 91-meter viaduct was completed in 1921 purely of stone, brick, and cement without a single piece of structural steel. It gracefully spans a dense emerald jungle gorge.",
                    "highlights": [
                      "Watch the vibrant blue Ceylon train cross above tea valleys",
                      "Scenic viewpoint cafes nestled in the surrounding forest slopes",
                      "Easy connection to Little Adam's Peak hiking trail"
                    ],
                    "lat": 6.8768,
                    "lng": 81.0608
                  },
                  {
                    "name": "Peradeniya Royal Botanical Gardens",
                    "category": "Historic Botanical Garden",
                    "image": "https://images.unsplash.com/photo-1513836279014-a89f7a76ae86?w=1000&q=80",
                    "hours": "7:30 AM – 6:00 PM Daily",
                    "fee": "Foreigners: LKR 3,000 (~$9.50) · Children: LKR 1,500",
                    "duration": "2.5 – 3 Hours",
                    "bestTime": "Morning (8:30–11:00 AM)",
                    "dressCode": "Comfortable walking shoes; bring an umbrella for brief mountain showers.",
                    "description": "Dating back to 1371 as a royal pleasure garden near the Mahaweli River, this 147-acre sanctuary showcases over 4,000 documented plant species, including towering Cook's pines, a giant Javan fig tree, and an orchid pavilion.",
                    "highlights": [
                      "Famous Avenue of Royal Palms and Cannonball Fruit Tree planted by King George",
                      "National Orchid House with hundreds of rare tropical blooms",
                      "Giant Javan Fig Tree spanning an umbrella canopy of 2,400 sq meters"
                    ],
                    "lat": 7.2718,
                    "lng": 80.5954
                  }
                ]
                """.trim();

            String southDestinations = """
                [
                  {
                    "name": "Galle Dutch Fort & Lighthouse",
                    "category": "UNESCO Coastal Fortress",
                    "image": "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?w=1000&q=80",
                    "hours": "Open 24/7 (Boutiques & cafes open 10:00 AM – 9:00 PM)",
                    "fee": "Free Public Access",
                    "duration": "3 – 4 Hours",
                    "bestTime": "Late afternoon for rampart walks and sunset at Flag Rock",
                    "description": "First fortified by the Portuguese in 1588 and extensively rebuilt by the Dutch East India Company in the 17th century. Stroll past whitewashed colonial villas, artisan boutiques, jewelers, and the iconic white Galle Lighthouse.",
                    "highlights": [
                      "Sunset promenade along Flag Rock and Sun Bastion ramparts",
                      "1939 Galle Lighthouse framed by towering palm trees",
                      "Dutch Reformed Church and Old Dutch Hospital oceanfront dining precinct"
                    ],
                    "lat": 6.027,
                    "lng": 80.2173
                  },
                  {
                    "name": "Mirissa Blue Whale Watching Safari",
                    "category": "Marine Wildlife Expedition",
                    "image": "https://images.unsplash.com/photo-1518709268805-4e9042af9f23?w=1000&q=80",
                    "hours": "Safaris depart daily at 6:30 AM (Nov – Apr is peak season)",
                    "fee": "Approx. $45 – $65 per person on licensed catamarans",
                    "duration": "3.5 – 5 Hours",
                    "bestTime": "November through April for calm seas & high sighting rates",
                    "description": "Mirissa waters sit alongside a deep continental shelf trench, creating one of the planet's greatest natural feeding grounds for Blue Whales — the largest creatures ever to inhabit the earth — alongside sperm whales and spinner dolphins.",
                    "highlights": [
                      "High encounter rate with majestic 30-meter Blue Whales",
                      "Playful pods of hundreds of Spinner Dolphins swimming alongside the bow",
                      "Coconut Tree Hill panoramic photo spot overlooking Mirissa Bay"
                    ],
                    "lat": 5.9482,
                    "lng": 80.4578
                  },
                  {
                    "name": "Unawatuna Beach & Jungle Beach",
                    "category": "Tropical Beach & Snorkeling",
                    "image": "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?w=1000&q=80",
                    "hours": "Open daily (Beach clubs open until late)",
                    "fee": "Free Public Access",
                    "duration": "Half Day to Full Day",
                    "bestTime": "Morning for snorkeling; evenings for seaside candlelit dinners",
                    "description": "A crescent-shaped bay protected by an offshore coral reef, making it one of Sri Lanka's safest and most pleasant beaches for ocean swimming, paddleboarding, snorkeling, and fresh seafood barbecue on the sand.",
                    "highlights": [
                      "Gentle ocean conditions ideal for swimming and family beach days",
                      "Hidden Jungle Beach trek surrounded by lush coastal rainforest",
                      "Japanese Peace Pagoda with panoramic vistas across Galle harbor"
                    ],
                    "lat": 6.0104,
                    "lng": 80.2486
                  }
                ]
                """.trim();

            String safariDestinations = """
                [
                  {
                    "name": "Yala National Park (Block 1 Safari)",
                    "category": "Wildlife National Park",
                    "image": "https://images.unsplash.com/photo-1561731216-c3a4d99437d5?w=1000&q=80",
                    "hours": "Morning Safari: 6:00 AM – 10:00 AM · Afternoon: 2:30 PM – 6:00 PM",
                    "fee": "Park permit + Private 4x4 Safari Jeep: ~$65 – $90 / vehicle",
                    "duration": "4 Hours (Half Day) or 8 Hours (Full Day)",
                    "bestTime": "Dawn (6:00 AM) or late afternoon (4:00 PM) for leopard movement",
                    "dressCode": "Neutral khakis, safari hat, zoom lens, binoculars.",
                    "description": "Yala is globally renowned for hosting the highest density of wild leopards on earth. Its diverse ecosystem combines moist monsoon forests, freshwater lagoons, open plains, and rocky sea crags facing the roaring Indian Ocean.",
                    "highlights": [
                      "Highest chance of spotting the elusive Sri Lankan Leopard (Panthera pardus kotiya)",
                      "Wild elephant herds drinking at waterholes alongside mugger crocodiles",
                      "Over 215 bird species including crested serpent eagles and painted storks"
                    ],
                    "lat": 6.3683,
                    "lng": 81.5273
                  },
                  {
                    "name": "Udawalawe Elephant Transit Home & Park",
                    "category": "Elephant Conservation Reserve",
                    "image": "https://images.unsplash.com/photo-1557050543-4d5f4e07ef46?w=1000&q=80",
                    "hours": "Feeding Times: 9:00 AM, 12:00 PM, 3:00 PM, 6:00 PM Daily",
                    "fee": "Transit Home: LKR 1,000 · Safari Jeep: ~$45 – $60",
                    "duration": "3 – 4 Hours",
                    "bestTime": "Catch the 12:00 PM or 3:00 PM milk feeding session",
                    "description": "A world-class rehabilitation facility supported by the Born Free Foundation, where orphaned baby elephants are nurtured before being reintroduced back into the wild plains of Udawalawe National Park.",
                    "highlights": [
                      "Watch dozens of rescued baby elephants enthusiastically fed warm milk",
                      "Guaranteed wild elephant sightings on the open grassland reservoir shores",
                      "Zero human contact policy ensuring wild instincts remain intact"
                    ],
                    "lat": 6.4442,
                    "lng": 80.8872
                  }
                ]
                """.trim();

            String eastDestinations = """
                [
                  {
                    "name": "Koneswaram Kovil & Swami Rock (Lovers Leap)",
                    "category": "Sacred Hindu Cliff Temple",
                    "image": "https://images.unsplash.com/photo-1544735716-392fe2489ffa?w=1000&q=80",
                    "hours": "6:00 AM – 1:00 PM, 4:00 PM – 7:00 PM Daily",
                    "fee": "Free Entry",
                    "duration": "1.5 – 2 Hours",
                    "bestTime": "Morning or sunset for cool breezes and spectacular sea views",
                    "dressCode": "Modest attire; male visitors remove shirts as Hindu custom.",
                    "description": "Revered as the 'Kailash of the South', this ancient temple dedicated to Lord Shiva perches dramatically atop a sheer 400-foot maritime cliff known as Swami Rock overlooking the turquoise Trincomalee natural harbor.",
                    "highlights": [
                      "Colossal gilded statue of seated Lord Shiva gazing over the bay",
                      "Historic 'Lovers Leap' precipice with sweeping ocean views",
                      "Seasonal blue whale and dolphin spotting directly from the cliff edge"
                    ],
                    "lat": 8.5835,
                    "lng": 81.2407
                  },
                  {
                    "name": "Pigeon Island Marine National Park",
                    "category": "Coral Reef Sanctuary",
                    "image": "https://images.unsplash.com/photo-1544551763-46a013bb70d5?w=1000&q=80",
                    "hours": "8:00 AM – 5:00 PM (May to October is peak dry season)",
                    "fee": "Boat transfer + Park entry: ~$30 – $40 per person",
                    "duration": "3 – 4 Hours",
                    "bestTime": "Morning 8:30 AM when underwater visibility exceeds 20 meters",
                    "dressCode": "Swimwear, reef-safe sunscreen, waterproof phone pouch.",
                    "description": "One of only two marine national parks in Sri Lanka, boasting pristine shallow coral gardens teeming with over 300 reef fish species, friendly sea turtles, and docile juvenile blacktip reef sharks.",
                    "highlights": [
                      "Swim alongside harmless Blacktip Reef Sharks in 2-meter clear water",
                      "Encounter Hawksbill and Green Sea Turtles feeding on sea grass",
                      "Powder-white coral beach surrounded by crystal turquoise lagoon"
                    ],
                    "lat": 8.7188,
                    "lng": 81.2057
                  }
                ]
                """.trim();

            String jaffnaDestinations = """
                [
                  {
                    "name": "Nallur Kandaswamy Kovil",
                    "category": "Grand Dravidian Hindu Temple",
                    "image": "https://images.unsplash.com/photo-1590076212450-48e028b17b6d?w=1000&q=80",
                    "hours": "4:30 AM – 7:00 PM Daily (Grand Pujas at 5:00 AM & 5:00 PM)",
                    "fee": "Free Entry",
                    "duration": "1.5 Hours",
                    "bestTime": "During the auspicious evening Pooja at 5:00 PM",
                    "dressCode": "Traditional temple dress; men enter bare-chested; footwear removed.",
                    "description": "Originally founded in 948 AD, Nallur Kandaswamy Kovil is the spiritual heart of the Sri Lankan Tamil community. The temple features golden entrance towers (gopurams), brass oil lamps, and sacred ponds.",
                    "highlights": [
                      "Soaring 9-tier golden Gopuram tower with intricate stone sculptures",
                      "Mesmerizing spiritual atmosphere with rhythmic Nadaswaram horn music",
                      "Famous annual 25-day Nallur Festival featuring giant chariot processions"
                    ],
                    "lat": 9.6744,
                    "lng": 80.0294
                  },
                  {
                    "name": "Jaffna Dutch Fort & Public Library",
                    "category": "Colonial Star Fortress & Cultural Landmark",
                    "image": "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?w=1000&q=80",
                    "hours": "8:00 AM – 6:00 PM Daily",
                    "fee": "Free Public Access",
                    "duration": "2 Hours",
                    "bestTime": "4:30 PM for sunset over the Jaffna lagoon",
                    "description": "Originally built by the Portuguese in 1618 and transformed into a star fortress by the Dutch in 1680 out of local coral limestone. Enjoy breezy rampart strolls overlooking the lagoon and visit the nearby historic Jaffna Library.",
                    "highlights": [
                      "Well-preserved colonial pentagonal ramparts and moat",
                      "Breathtaking sunset views across Jaffna lagoon and causeways",
                      "Majestic Indo-Saracenic architecture of the nearby Jaffna Public Library"
                    ],
                    "lat": 9.6582,
                    "lng": 80.0094
                  }
                ]
                """.trim();

            List<com.ominiyet.system.entity.content.RegionGuide> initialRegions = List.of(
                com.ominiyet.system.entity.content.RegionGuide.builder()
                    .slug("colombo")
                    .name("Colombo & West Coast")
                    .province("Western Province")
                    .subtitle("Temples, colonial fort & coastal vibrance")
                    .days("1–2 Days")
                    .icon("Building2")
                    .associatedDistrictIds("colombo,gampaha,kalutara")
                    .pinX(75.0)
                    .pinY(590.0)
                    .pinLabel("Colombo")
                    .overview("Sri Lanka's oceanfront metropolis — blending bustling spice bazaars, sacred Buddhist lake temples, colonial clocktowers, and modern luxury dining along the Indian Ocean promenade.")
                    .tags("Historic Temples,Street Food,Oceanfront,Shopping")
                    .destinationsJson(colomboDestinations)
                    .displayOrder(1)
                    .isActive(true)
                    .build(),
                com.ominiyet.system.entity.content.RegionGuide.builder()
                    .slug("cultural-triangle")
                    .name("Cultural Triangle")
                    .province("Central / North Central")
                    .subtitle("Ancient capitals, Sigiriya rock & royal caves")
                    .days("2–3 Days")
                    .icon("Landmark")
                    .associatedDistrictIds("matale,anuradhapura,polonnaruwa")
                    .pinX(200.0)
                    .pinY(340.0)
                    .pinLabel("Cultural Triangle")
                    .overview("The cradle of ancient Sinhalese civilization. Explore monumental rock fortresses rising from green jungles, 2,000-year-old Buddhist stupas, and cave monasteries adorned with timeless royal frescoes.")
                    .tags("UNESCO World Heritage,Ancient Ruins,Archaeology,Jungle Views")
                    .destinationsJson(culturalDestinations)
                    .displayOrder(2)
                    .isActive(true)
                    .build(),
                com.ominiyet.system.entity.content.RegionGuide.builder()
                    .slug("hill-country")
                    .name("Hill Country & Ella")
                    .province("Central & Uva Provinces")
                    .subtitle("Misty tea estates, scenic blue train & waterfalls")
                    .days("2–3 Days")
                    .icon("Trees")
                    .associatedDistrictIds("kandy,nuwara-eliya,badulla")
                    .pinX(215.0)
                    .pinY(520.0)
                    .pinLabel("Hill Country")
                    .overview("Emerald mountains carpeted in world-renowned Ceylon tea estates, tumbling waterfalls, dramatic hiking ridgelines, and the world's most scenic colonial railway journeys.")
                    .tags("Tea Plantations,Scenic Trains,Hiking Trails,Cool Climate")
                    .destinationsJson(hillDestinations)
                    .displayOrder(3)
                    .isActive(true)
                    .build(),
                com.ominiyet.system.entity.content.RegionGuide.builder()
                    .slug("south-coast")
                    .name("South Coast & Galle")
                    .province("Southern Province")
                    .subtitle("Historic ramparts, blue whales & surf breaks")
                    .days("2–4 Days")
                    .icon("Palmtree")
                    .associatedDistrictIds("galle,matara")
                    .pinX(125.0)
                    .pinY(720.0)
                    .pinLabel("South Coast")
                    .overview("The jewel of the Indian Ocean — where 400-year-old Dutch colonial cobblestone ramparts meet world-class surf breaks, nesting sea turtle sanctuaries, and blue whale watching safaris.")
                    .tags("Galle Fort,Surfing,Whale Watching,Coastal Dining")
                    .destinationsJson(southDestinations)
                    .displayOrder(4)
                    .isActive(true)
                    .build(),
                com.ominiyet.system.entity.content.RegionGuide.builder()
                    .slug("safari-country")
                    .name("Safari Country (Yala & Udawalawe)")
                    .province("Southern & Uva Provinces")
                    .subtitle("Planet's highest leopard density & wild elephant herds")
                    .days("2–3 Days")
                    .icon("Compass")
                    .associatedDistrictIds("hambantota,moneragala")
                    .pinX(275.0)
                    .pinY(680.0)
                    .pinLabel("Safari Country")
                    .overview("Raw untamed African-style wilderness on an Asian island. Track wild Ceylon leopards stalking coastal scrub jungles, encounter 400-strong elephant herds, and witness sloth bears grazing on seasonal palu berries.")
                    .tags("Leopard Safaris,Elephant Herds,Bird Watching,Wilderness")
                    .destinationsJson(safariDestinations)
                    .displayOrder(5)
                    .isActive(true)
                    .build(),
                com.ominiyet.system.entity.content.RegionGuide.builder()
                    .slug("east-coast")
                    .name("East Coast & Trincomalee")
                    .province("Eastern Province")
                    .subtitle("Pristine white sand, surf point breaks & coral islands")
                    .days("2–3 Days")
                    .icon("Waves")
                    .associatedDistrictIds("trincomalee,batticaloa,ampara")
                    .pinX(310.0)
                    .pinY(350.0)
                    .pinLabel("East Coast")
                    .overview("When the southwest monsoon brings rain to Galle, the East Coast basks in glorious tropical sunshine from May to September. Experience untouched white beaches, world-renowned surf at Arugam Bay, and marine coral sanctuaries.")
                    .tags("Pigeon Island,Arugam Bay Surf,Hindu Temples,Whale Spotting")
                    .destinationsJson(eastDestinations)
                    .displayOrder(6)
                    .isActive(true)
                    .build(),
                com.ominiyet.system.entity.content.RegionGuide.builder()
                    .slug("jaffna-north")
                    .name("Jaffna & The Northern Peninsula")
                    .province("Northern Province")
                    .subtitle("Dravidian kovils, Dutch star fort & island ferry adventures")
                    .days("2 Days")
                    .icon("Castle")
                    .associatedDistrictIds("jaffna,kilinochchi,mannar,mullaitivu,vavuniya")
                    .pinX(145.0)
                    .pinY(95.0)
                    .pinLabel("Jaffna & North")
                    .overview("A culturally distinct world steeped in vibrant Hindu traditions, towering golden kovil gopurams, quiet Palmyra palm landscapes, wild horses of Delft Island, and mouthwatering northern crab curries.")
                    .tags("Tamil Heritage,Dravidian Architecture,Delft Island,Northern Food")
                    .destinationsJson(jaffnaDestinations)
                    .displayOrder(7)
                    .isActive(true)
                    .build()
            );

            regionGuideRepository.saveAll(initialRegions);
            log.info("DataInitializer: seeded {} Region Guides with interactive map coordinates and destinations.", initialRegions.size());
        }
    }

    private void seedVehicles() {
        if (vehicleRepository.count() == 0) {
            List<com.ominiyet.system.entity.vehicle.Vehicle> initialVehicles = List.of(
                com.ominiyet.system.entity.vehicle.Vehicle.builder()
                    .slug("sedan")
                    .category("Sedan · Economy")
                    .name("Toyota Prius / Honda Grace")
                    .model("Late-model Hybrid Sedan")
                    .imageUrl("https://images.unsplash.com/photo-1549399542-7e3f8b79c341?w=900&q=80")
                    .passengers("1–3 Pax")
                    .luggage("2 Large + 2 Small Bags")
                    .ratePerDay(35.0)
                    .badge("Most Popular")
                    .description("Ultra-quiet, fuel-efficient hybrid sedan providing a silky-smooth ride along coastlines and highways. Features dual-zone climate control and onboard 4G Wi-Fi.")
                    .specs("1–3 Pax, A/C, WiFi, Insured")
                    .features("Dedicated Tourist Chauffeur, Full Climate Control A/C, Onboard High-Speed 4G Wi-Fi, Comprehensive Passenger Insurance, Highway Tolls & Fuel Included, Bottled Mineral Water")
                    .recommendedFor("Solo travelers, couples, or small families exploring the south coast and cultural triangle.")
                    .displayOrder(1)
                    .isActive(true)
                    .build(),
                com.ominiyet.system.entity.vehicle.Vehicle.builder()
                    .slug("suv")
                    .category("SUV · Premium")
                    .name("Honda Vezel / Toyota Corolla Cross")
                    .model("High-Clearance Premium SUV")
                    .imageUrl("https://images.unsplash.com/photo-1533473359331-0135ef1b58bf?w=900&q=80")
                    .passengers("1–4 Pax")
                    .luggage("3 Large + 3 Small Bags")
                    .ratePerDay(55.0)
                    .badge("Ideal for Hill Country")
                    .description("High road clearance and elevated seating for superior mountain panoramic visibility. Perfect for winding roads between Kandy, Nuwara Eliya, and Ella.")
                    .specs("1–4 Pax, A/C, WiFi, Large Boot")
                    .features("High Ground Clearance for Hills, Elevated Panoramic Windows, Powerful Hill-Assist Transmission, Dedicated Licensed Chauffeur, USB Quick-Charging Ports, Fuel & All Highway Tolls Included")
                    .recommendedFor("Couples & small groups taking mountain routes and scenic highland passes.")
                    .displayOrder(2)
                    .isActive(true)
                    .build(),
                com.ominiyet.system.entity.vehicle.Vehicle.builder()
                    .slug("van")
                    .category("Van · Family & Groups")
                    .name("Toyota HiAce / KDH")
                    .model("Luxury High-Roof Passenger Van")
                    .imageUrl("https://images.unsplash.com/photo-1570125909232-eb263c188f7e?w=900&q=80")
                    .passengers("5–9 Pax")
                    .luggage("8 Large Bags + Handbags")
                    .ratePerDay(75.0)
                    .badge("Family Favorite")
                    .description("Generous headroom and legroom with individual reclining bucket seats. High-capacity luggage compartment and dual roof-mounted air conditioning vents for maximum comfort.")
                    .specs("5–9 Pax, A/C, WiFi, Full Cover")
                    .features("Individual Reclining Bucket Seats, Dual Front & Rear Roof A/C, Spacious Luggage Boot, Microphone for Guided Commentary, Driver Accommodation Covered, Complimentary Chilled Waters")
                    .recommendedFor("Extended families, groups of friends, or travelers carrying surfboards and camping gear.")
                    .displayOrder(3)
                    .isActive(true)
                    .build(),
                com.ominiyet.system.entity.vehicle.Vehicle.builder()
                    .slug("executive")
                    .category("Executive · Luxury")
                    .name("Mercedes / BMW Executive")
                    .model("German Luxury Executive Sedan")
                    .imageUrl("https://images.unsplash.com/photo-1563720223185-11003d516935?w=900&q=80")
                    .passengers("1–4 Pax")
                    .luggage("2 Large Hardcases")
                    .ratePerDay(120.0)
                    .badge("VIP Luxury")
                    .description("Prestige travel for executive business, diplomats, and luxury wedding couples. Premium leather appointments, whisper-quiet cabin acoustics, and our senior-most chauffeurs.")
                    .specs("1–4 Pax, A/C, Chauffeur, Premium")
                    .features("Senior VIP Uniformed Chauffeur, Hand-Stitched Leather Upholstery, Premium Sound & Noise Cancellation, Cold Towels & Refreshments, Expressway Fast-Track Access, Airport VIP Concierge Hand-off")
                    .recommendedFor("Business executives, VIP guests, honeymooners seeking ultimate distinction.")
                    .displayOrder(4)
                    .isActive(true)
                    .build()
            );

            vehicleRepository.saveAll(initialVehicles);
            log.info("DataInitializer: seeded {} Chauffeur Vehicles.", initialVehicles.size());
        }
    }

    private void seedAirportTransfers() {
        if (airportTransferRepository.count() == 0) {
            List<com.ominiyet.system.entity.vehicle.AirportTransfer> transfers = List.of(
                com.ominiyet.system.entity.vehicle.AirportTransfer.builder()
                    .destination("Colombo City Center")
                    .approxTime("45 mins")
                    .sedanRate(30.0)
                    .vanRate(45.0)
                    .displayOrder(1)
                    .isActive(true)
                    .build(),
                com.ominiyet.system.entity.vehicle.AirportTransfer.builder()
                    .destination("Negombo Beach / Hotel")
                    .approxTime("25 mins")
                    .sedanRate(20.0)
                    .vanRate(30.0)
                    .displayOrder(2)
                    .isActive(true)
                    .build(),
                com.ominiyet.system.entity.vehicle.AirportTransfer.builder()
                    .destination("Galle Fort / Unawatuna (Ominiyet Villa)")
                    .approxTime("1 hr 45 mins")
                    .sedanRate(70.0)
                    .vanRate(95.0)
                    .displayOrder(3)
                    .isActive(true)
                    .build(),
                com.ominiyet.system.entity.vehicle.AirportTransfer.builder()
                    .destination("Bentota / Beruwala")
                    .approxTime("1 hr 15 mins")
                    .sedanRate(55.0)
                    .vanRate(75.0)
                    .displayOrder(4)
                    .isActive(true)
                    .build(),
                com.ominiyet.system.entity.vehicle.AirportTransfer.builder()
                    .destination("Mirissa / Weligama")
                    .approxTime("2 hrs 15 mins")
                    .sedanRate(85.0)
                    .vanRate(110.0)
                    .displayOrder(5)
                    .isActive(true)
                    .build(),
                com.ominiyet.system.entity.vehicle.AirportTransfer.builder()
                    .destination("Kandy (Hill Capital)")
                    .approxTime("2 hrs 45 mins")
                    .sedanRate(65.0)
                    .vanRate(90.0)
                    .displayOrder(6)
                    .isActive(true)
                    .build(),
                com.ominiyet.system.entity.vehicle.AirportTransfer.builder()
                    .destination("Sigiriya / Dambulla")
                    .approxTime("3 hrs 30 mins")
                    .sedanRate(85.0)
                    .vanRate(115.0)
                    .displayOrder(7)
                    .isActive(true)
                    .build(),
                com.ominiyet.system.entity.vehicle.AirportTransfer.builder()
                    .destination("Ella / Nuwara Eliya")
                    .approxTime("4 hrs 30 mins")
                    .sedanRate(115.0)
                    .vanRate(150.0)
                    .displayOrder(8)
                    .isActive(true)
                    .build()
            );

            airportTransferRepository.saveAll(transfers);
            log.info("DataInitializer: seeded {} Airport Transfer routes.", transfers.size());
        }
    }

    private void seedVehicleBookings() {
        if (vehicleBookingRepository.count() == 0) {
            List<com.ominiyet.system.entity.vehicle.VehicleBooking> bookings = List.of(
                com.ominiyet.system.entity.vehicle.VehicleBooking.builder()
                    .bookingRef("OMN-V-102941")
                    .fullName("Oliver Queen")
                    .email("oliver@starling.co.uk")
                    .phone("+44 7911 123456")
                    .country("United Kingdom")
                    .serviceType("DAILY_RENTAL")
                    .vehicleName("Toyota Prius / Honda Grace")
                    .vehicleSlug("sedan")
                    .pickupLocation("Bandaranaike Intl Airport (CMB)")
                    .dropoffLocation("Galle Fort (Ominiyet Villa)")
                    .pickupDate("2026-10-10")
                    .returnDate("2026-10-14")
                    .rentalDays(4)
                    .ratePerDay(35.0)
                    .estimatedTotal(140.0)
                    .passengersCount(2)
                    .withChauffeur(true)
                    .status("CONFIRMED")
                    .specialRequests("Would love a chauffeur who knows good south coast seafood spots.")
                    .adminNotes("Driver assigned: Mr. Sunil (Toyota Prius WP-CAB-4021).")
                    .build(),
                com.ominiyet.system.entity.vehicle.VehicleBooking.builder()
                    .bookingRef("OMN-V-294812")
                    .fullName("Sophie Dubois")
                    .email("sophie.dubois@voyage.fr")
                    .phone("+33 612 345678")
                    .country("France")
                    .serviceType("DAILY_RENTAL")
                    .vehicleName("Toyota HiAce / KDH")
                    .vehicleSlug("van")
                    .pickupLocation("Colombo City")
                    .dropoffLocation("Ella / Nuwara Eliya")
                    .pickupDate("2026-10-15")
                    .returnDate("2026-10-22")
                    .rentalDays(7)
                    .ratePerDay(75.0)
                    .estimatedTotal(525.0)
                    .passengersCount(6)
                    .withChauffeur(true)
                    .status("PENDING")
                    .specialRequests("Family traveling with 2 young children. Need 2 child safety seats.")
                    .build(),
                com.ominiyet.system.entity.vehicle.VehicleBooking.builder()
                    .bookingRef("OMN-V-583921")
                    .fullName("Alexander Wright")
                    .email("alex.wright@sydney.com.au")
                    .phone("+61 412 345 678")
                    .country("Australia")
                    .serviceType("AIRPORT_TRANSFER")
                    .vehicleName("Airport Transfer to Galle Fort / Unawatuna")
                    .vehicleSlug("suv")
                    .pickupLocation("Bandaranaike Intl Airport (CMB)")
                    .dropoffLocation("Ominiyet Villa, Unawatuna")
                    .pickupDate("2026-10-08")
                    .returnDate("2026-10-08")
                    .rentalDays(1)
                    .ratePerDay(70.0)
                    .estimatedTotal(70.0)
                    .passengersCount(3)
                    .flightNumber("UL 309 (14:30 Touchdown)")
                    .withChauffeur(true)
                    .status("COMPLETED")
                    .specialRequests("Flight touches down at 14:30. Chauffeur to wait at arrivals with name board.")
                    .adminNotes("Transferred smoothly to Ominiyet Villa. Client left 5-star tip.")
                    .build()
            );

            vehicleBookingRepository.saveAll(bookings);
            log.info("DataInitializer: seeded {} Vehicle Bookings.", bookings.size());
        }
    }

    private void seedWhyOminiyet() {
        if (whyOminiyetSectionRepository.count() == 0) {
            com.ominiyet.system.entity.content.WhyOminiyetSection section = com.ominiyet.system.entity.content.WhyOminiyetSection.builder()
                    .tagline("WHY OMINIYET")
                    .heading("We Don't Just Book Trips. We Craft Memories.")
                    .subheading("Trusted by travellers from 40+ countries, our team lives and breathes Sri Lanka — and it shows in every itinerary we create.")
                    .badgeYears("10+")
                    .badgeTitle("Years of")
                    .badgeSubtitle("Island Expertise")
                    .backImageUrl("https://images.unsplash.com/photo-1544735716-392fe2489ffa?w=800&q=80")
                    .frontImageUrl("https://images.unsplash.com/photo-1507525428034-b723cf961d3e?w=800&q=80")
                    .build();
            whyOminiyetSectionRepository.save(section);
            log.info("DataInitializer: seeded Why Ominiyet Section.");
        }

        if (whyOminiyetFeatureRepository.count() == 0) {
            List<com.ominiyet.system.entity.content.WhyOminiyetFeature> features = List.of(
                    com.ominiyet.system.entity.content.WhyOminiyetFeature.builder()
                            .title("Deep Local Knowledge")
                            .description("Our guides know the hidden waterfall behind the tourist trail, the family-run restaurant locals actually eat at, and the best angle for sunrise at Sigiriya.")
                            .icon("Compass")
                            .iconBg("bg-teal-50")
                            .iconColor("text-[#1A7A6E]")
                            .displayOrder(1)
                            .isActive(true)
                            .build(),
                    com.ominiyet.system.entity.content.WhyOminiyetFeature.builder()
                            .title("Safety First, Always")
                            .description("All drivers are licensed, background-checked, and first-aid trained. Every vehicle is comprehensively insured. We've completed 2,400+ trips without incident.")
                            .icon("ShieldCheck")
                            .iconBg("bg-amber-50")
                            .iconColor("text-[#FF6500]")
                            .displayOrder(2)
                            .isActive(true)
                            .build(),
                    com.ominiyet.system.entity.content.WhyOminiyetFeature.builder()
                            .title("Completely Personalised")
                            .description("No cookie-cutter tours here. Every itinerary is designed from scratch for you — your dates, your budget, your style of travel.")
                            .icon("Target")
                            .iconBg("bg-rose-50")
                            .iconColor("text-rose-500")
                            .displayOrder(3)
                            .isActive(true)
                            .build(),
                    com.ominiyet.system.entity.content.WhyOminiyetFeature.builder()
                            .title("24/7 On-Trip Support")
                            .description("Our team is reachable by WhatsApp throughout your journey. Any issue, any hour — we're there.")
                            .icon("PhoneCall")
                            .iconBg("bg-stone-100")
                            .iconColor("text-stone-700")
                            .displayOrder(4)
                            .isActive(true)
                            .build(),
                    com.ominiyet.system.entity.content.WhyOminiyetFeature.builder()
                            .title("Transparent Pricing")
                            .description("We quote everything in USD upfront. No hidden fees, no last-minute surprises. What we quote is what you pay.")
                            .icon("CircleDollarSign")
                            .iconBg("bg-emerald-50")
                            .iconColor("text-emerald-700")
                            .displayOrder(5)
                            .isActive(true)
                            .build()
            );
            whyOminiyetFeatureRepository.saveAll(features);
            log.info("DataInitializer: seeded {} Why Ominiyet Features.", features.size());
        }
    }
}
