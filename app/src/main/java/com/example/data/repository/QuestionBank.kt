package com.example.data.repository

import com.example.data.model.Question
import com.example.data.model.Topic

object QuestionBank {
  val allQuestions: List<Question> = listOf(
    // Topic 1: Constitution & Democracy
    Question(
      id = "const_01",
      topic = Topic.CONSTITUTION_DEMOCRACY,
      questionEn = "How many members of parliament (kansanedustaja) are elected to the Finnish Parliament (Eduskunta)?",
      questionFi = "Kuinka monta kansanedustajaa Suomen eduskuntaan valitaan?",
      optionsEn = listOf("150 members", "200 members", "250 members", "300 members"),
      optionsFi = listOf("150 jäsentä", "200 jäsentä", "250 jäsentä", "300 jäsentä"),
      correctIndex = 1,
      explanationEn = "The Parliament of Finland (Eduskunta) consists of 200 members elected every four years through direct, proportional representation.",
      explanationFi = "Suomen eduskuntaan kuuluu 200 kansanedustajaa, jotka valitaan neljän vuoden välein suorilla ja suhteellisilla vaaleilla."
    ),
    Question(
      id = "const_02",
      topic = Topic.CONSTITUTION_DEMOCRACY,
      questionEn = "How long is the term of office for the President of the Republic of Finland?",
      questionFi = "Kuinka pitkä on Suomen tasavallan presidentin toimikausi?",
      optionsEn = listOf("4 years", "5 years", "6 years", "7 years"),
      optionsFi = listOf("4 vuotta", "5 vuotta", "6 vuotta", "7 vuotta"),
      correctIndex = 2,
      explanationEn = "The President is elected for a 6-year term and can serve a maximum of two consecutive terms.",
      explanationFi = "Tasavallan presidentti valitaan kuuden vuoden toimikaudeksi, ja sama henkilö voi toimia presidenttinä enintään kaksi peräkkäistä kautta."
    ),
    Question(
      id = "const_03",
      topic = Topic.CONSTITUTION_DEMOCRACY,
      questionEn = "According to the Constitution of Finland, in whom is sovereign power vested?",
      questionFi = "Kenen hallussa valtiovalta Suomessa perustuslain mukaan on?",
      optionsEn = listOf(
        "The Prime Minister and Cabinet",
        "The President of the Republic",
        "The Supreme Court",
        "The people, represented by Parliament"
      ),
      optionsFi = listOf(
        "Pääministerin ja valtioneuvoston",
        "Tasavallan presidentin",
        "Korkeimman oikeuden",
        "Kansan, jota edustaa eduskunta"
      ),
      correctIndex = 3,
      explanationEn = "Section 2 of the Constitution states: 'Sovereign power in Finland belongs to the people, represented by Parliament.'",
      explanationFi = "Perustuslain 2 § mukaan: 'Valtiovalta Suomessa kuuluu kansalle, jota edustaa valtiopäiville kokoontunut eduskunta.'"
    ),
    Question(
      id = "const_04",
      topic = Topic.CONSTITUTION_DEMOCRACY,
      questionEn = "What is the minimum voting age in Finnish parliamentary and municipal elections?",
      questionFi = "Mikä on äänioikeuden vähimmäisikä Suomen eduskunta- ja kuntavaaleissa?",
      optionsEn = listOf("16 years", "18 years", "20 years", "21 years"),
      optionsFi = listOf("16 vuotta", "18 vuotta", "20 vuotta", "21 vuotta"),
      correctIndex = 1,
      explanationEn = "Every Finnish citizen who has reached 18 years of age on or before election day has the right to vote in national elections.",
      explanationFi = "Jokaisella Suomen kansalaisella, joka täyttää 18 vuotta viimeistään vaalipäivänä, on äänioikeus valtiollisissa vaaleissa."
    ),
    Question(
      id = "const_05",
      topic = Topic.CONSTITUTION_DEMOCRACY,
      questionEn = "Who appoints the Prime Minister of Finland after government negotiations?",
      questionFi = "Kuka nimittää Suomen pääministerin hallitusneuvottelujen jälkeen?",
      optionsEn = listOf(
        "The Supreme Administrative Court",
        "The President of the Republic, based on Parliament's election",
        "The Chancellor of Justice",
        "The Speaker of Parliament alone"
      ),
      optionsFi = listOf(
        "Korkein hallinto-oikeus",
        "Tasavallan presidentti eduskunnan valinnan perusteella",
        "Oikeuskansleri",
        "Eduskunnan puhemies yksin"
      ),
      correctIndex = 1,
      explanationEn = "Parliament elects the Prime Minister, whom the President of the Republic then officially appoints to head the Government.",
      explanationFi = "Eduskunta valitsee pääministerin, jonka tasavallan presidentti nimittää tehtäväänsä johtamaan valtioneuvostoa."
    ),
    Question(
      id = "const_06",
      topic = Topic.CONSTITUTION_DEMOCRACY,
      questionEn = "What are the two official national languages of Finland according to the Constitution?",
      questionFi = "Mitkä ovat Suomen perustuslain mukaan maan kaksi kansalliskieltä?",
      optionsEn = listOf(
        "Finnish and English",
        "Finnish and Sami",
        "Finnish and Swedish",
        "Finnish and Russian"
      ),
      optionsFi = listOf(
        "Suomi ja englanti",
        "Suomi ja saame",
        "Suomi ja ruotsi",
        "Suomi ja venäjä"
      ),
      correctIndex = 2,
      explanationEn = "Section 17 of the Constitution affirms that the national languages of Finland are Finnish and Swedish.",
      explanationFi = "Perustuslain 17 § mukaan Suomen kansalliskielet ovat suomi ja ruotsi."
    ),

    // Topic 2: Society & Public Services
    Question(
      id = "soc_01",
      topic = Topic.SOCIETY_SERVICES,
      questionEn = "Which institution administers social security and basic financial benefits in Finland?",
      questionFi = "Mikä laitos vastaa Suomessa perusturvasta ja sosiaaliturvaetuuksista?",
      optionsEn = listOf("Vero (Tax Admin)", "Kela (Social Insurance Institution)", "Työmarkkinatori", "Migri"),
      optionsFi = listOf("Verohallinto", "Kela (Kansaneläkelaitos)", "Työmarkkinatori", "Migri"),
      correctIndex = 1,
      explanationEn = "Kela (Kansaneläkelaitos) is the government agency that provides social security benefits such as child benefit, student support, and sickness allowance.",
      explanationFi = "Kela (Kansaneläkelaitos) huolehtii Suomessa asuvien perusturvasta ja myöntää sosiaaliturvaetuuksia, kuten lapsilisiä ja asumistukea."
    ),
    Question(
      id = "soc_02",
      topic = Topic.SOCIETY_SERVICES,
      questionEn = "At what age does compulsory basic education (oppivelvollisuus) end in Finland today?",
      questionFi = "Minkä ikäisenä oppivelvollisuus päättyy nykyään Suomessa?",
      optionsEn = listOf("15 years", "16 years", "18 years (or completing upper secondary)", "21 years"),
      optionsFi = listOf("15 vuotta", "16 vuotta", "18 vuotta (tai toisen asteen suorittaminen)", "21 vuotta"),
      correctIndex = 2,
      explanationEn = "Under the reformed Compulsory Education Act, education is compulsory until the age of 18 or until completing upper secondary education (lukio or vocational school).",
      explanationFi = "Oppivelvollisuuslaissa oppivelvollisuus kestää siihen asti, kunnes nuori täyttää 18 vuotta tai suorittaa toisen asteen tutkinnon."
    ),
    Question(
      id = "soc_03",
      topic = Topic.SOCIETY_SERVICES,
      questionEn = "What is the primary role of the Tax Administration (Verohallinto) in Finland?",
      questionFi = "Mikä on Verohallinnon pääasiallinen tehtävä Suomessa?",
      optionsEn = listOf(
        "To manage public transport routes",
        "To collect taxes that fund welfare services, healthcare and education",
        "To grant citizenship certificates",
        "To oversee commercial banks"
      ),
      optionsFi = listOf(
        "Julkisen liikenteen reittien suunnittelu",
        "Verovarojen kerääminen julkisten palvelujen ja koulutuksen rahoittamiseen",
        "Kansalaisuustodistusten myöntäminen",
        "Liikepankkien valvonta"
      ),
      correctIndex = 1,
      explanationEn = "Taxes collected by Verohallinto fund Finland's universal public healthcare, free education, infrastructure, and security.",
      explanationFi = "Verohallinnon keräämillä veroilla rahoitetaan suomalaista hyvinvointiyhteiskuntaa, kuten terveydenhuoltoa, koulutusta ja turvallisuutta."
    ),
    Question(
      id = "soc_04",
      topic = Topic.SOCIETY_SERVICES,
      questionEn = "Which administrative entities organize public healthcare, social services, and rescue services in Finland?",
      questionFi = "Mitkä hallinnolliset alueet järjestävät Suomessa sosiaali- ja terveyspalvelut sekä pelastustoimen?",
      optionsEn = listOf(
        "Wellbeing services counties (Hyvinvointialueet)",
        "Municipalities (Kunnat) individually",
        "Regional State Administrative Agencies (AVI)",
        "Private insurance companies"
      ),
      optionsFi = listOf(
        "Hyvinvointialueet",
        "Kunnat itsenäisesti",
        "Aluehallintovirastot (AVI)",
        "Yksityiset vakuutusyhtiöt"
      ),
      correctIndex = 0,
      explanationEn = "Since the social and healthcare reform in 2023, 21 wellbeing services counties (plus the City of Helsinki) are responsible for public health and rescue services.",
      explanationFi = "Vuoden 2023 sote-uudistuksen myötä 21 hyvinvointialuetta ja Helsingin kaupunki vastaavat sosiaali- ja terveyspalveluista sekä pelastustoimesta."
    ),
    Question(
      id = "soc_05",
      topic = Topic.SOCIETY_SERVICES,
      questionEn = "What is the Finnish national emergency phone number for police, ambulance, and fire rescue?",
      questionFi = "Mikä on Suomen yleinen hätänumero poliisille, ensihoidolle ja palokunnalle?",
      optionsEn = listOf("911", "112", "100", "020202"),
      optionsFi = listOf("911", "112", "100", "020202"),
      correctIndex = 1,
      explanationEn = "112 is the single emergency phone number in Finland and across the European Union.",
      explanationFi = "112 on Suomen ja koko Euroopan unionin yhteinen hätänumero."
    ),
    Question(
      id = "soc_06",
      topic = Topic.SOCIETY_SERVICES,
      questionEn = "What principle forms the core foundation of Finnish gender equality (tasa-arvo) in workplace and family life?",
      questionFi = "Mikä periaate on Suomessa sukupuolten tasa-arvon ja perhe-elämän keskiössä?",
      optionsEn = listOf(
        "Equal rights, opportunities, and sharing of parental leaves regardless of gender",
        "Men are given preferential hiring for public posts",
        "Only mothers can take parental leave",
        "Salaries are negotiated solely based on age"
      ),
      optionsFi = listOf(
        "Yhtäläiset oikeudet, mahdollisuudet ja perhevapaiden tasainen jakautuminen sukupuolesta riippumatta",
        "Miehille annetaan etuoikeus virkoihin",
        "Vain äiti voi pitää perhevapaita",
        "Palkat määritellään vain iän perusteella"
      ),
      correctIndex = 0,
      explanationEn = "The Act on Equality between Women and Men promotes equal pay, career prospects, and encourages equal parenting via parental leave reforms.",
      explanationFi = "Tasa-arvolaki kieltää sukupuolisyrjinnän ja edistää tasa-arvoa työelämässä sekä perhevapaiden tasapuolista käyttöä."
    ),

    // Topic 3: History & Independence
    Question(
      id = "hist_01",
      topic = Topic.HISTORY_INDEPENDENCE,
      questionEn = "When did Finland declare its independence from Russia?",
      questionFi = "Milloin Suomi julistautui itsenäiseksi Venäjästä?",
      optionsEn = listOf("6 December 1917", "1 May 1918", "24 December 1920", "13 March 1940"),
      optionsFi = listOf("6. joulukuuta 1917", "1. toukokuuta 1918", "24. joulukuuta 1920", "13. maaliskuuta 1940"),
      correctIndex = 0,
      explanationEn = "Finland's Parliament approved the Declaration of Independence on 6 December 1917, which is celebrated annually as Independence Day (Itsenäisyyspäivä).",
      explanationFi = "Suomen eduskunta hyväksyi itsenäisyysjulistuksen 6. joulukuuta 1917, jota juhlitaan itsenäisyyspäivänä."
    ),
    Question(
      id = "hist_02",
      topic = Topic.HISTORY_INDEPENDENCE,
      questionEn = "Which country ruled Finland for over 600 years until 1809?",
      questionFi = "Minkä valtakunnan osana Suomi oli yli 600 vuotta aina vuoteen 1809 asti?",
      optionsEn = listOf("Norway", "Denmark", "Sweden", "Estonia"),
      optionsFi = listOf("Norja", "Tanska", "Ruotsi", "Viro"),
      correctIndex = 2,
      explanationEn = "Finland was part of the Kingdom of Sweden from the Middle Ages until 1809, when it became an autonomous Grand Duchy under the Russian Empire.",
      explanationFi = "Suomi kuului Ruotsin kuningaskuntaan keskiajalta vuoteen 1809 saakka, jolloin siitä tuli autonominen suuriruhtinaskunta Venäjän keisarikunnassa."
    ),
    Question(
      id = "hist_03",
      topic = Topic.HISTORY_INDEPENDENCE,
      questionEn = "In which year did Finnish women become among the first in the world to gain full voting rights and the right to run for parliament?",
      questionFi = "Minä vuonna suomalaiset naiset saivat täydet poliittiset oikeudet äänestää ja asettua ehdolle eduskuntavaaleissa?",
      optionsEn = listOf("1880", "1906", "1917", "1945"),
      optionsFi = listOf("1880", "1906", "1917", "1945"),
      correctIndex = 1,
      explanationEn = "In 1906, Finland introduced universal and equal suffrage, making Finnish women the first in Europe to gain the right to vote and the first in the world to stand as candidates.",
      explanationFi = "Vuonna 1906 Suomessa säädettiin yleinen ja yhtäläinen äänioikeus, jolloin naiset saivat ensimmäisinä Euroopassa äänioikeuden ja ensimmäisinä maailmassa oikeuden asettua ehdolle."
    ),
    Question(
      id = "hist_04",
      topic = Topic.HISTORY_INDEPENDENCE,
      questionEn = "What was the conflict between Finland and the Soviet Union from November 1939 to March 1940 called?",
      questionFi = "Mikä oli Suomen ja Neuvostoliiton välinen sota marraskuusta 1939 maaliskuuhun 1940?",
      optionsEn = listOf("The Crimean War", "The Winter War (Talvisota)", "The Lapland War", "The Seven Years' War"),
      optionsFi = listOf("Krimin sota", "Talvisota", "Lapin sota", "Seitsenvuotinen sota"),
      correctIndex = 1,
      explanationEn = "The Winter War (Talvisota) lasted 105 days in harsh winter conditions following the Soviet invasion on 30 November 1939.",
      explanationFi = "Talvisota käytiin 30.11.1939–13.3.1940, jolloin Suomi puolustautui Neuvostoliiton hyökkäystä vastaan ankarissa pakkasoloissa 105 päivää."
    ),
    Question(
      id = "hist_05",
      topic = Topic.HISTORY_INDEPENDENCE,
      questionEn = "In which year did Finland join the European Union (EU)?",
      questionFi = "Minä vuonna Suomesta tuli Euroopan unionin (EU) jäsen?",
      optionsEn = listOf("1973", "1989", "1995", "2004"),
      optionsFi = listOf("1973", "1989", "1995", "2004"),
      correctIndex = 2,
      explanationEn = "Finland joined the European Union on 1 January 1995 alongside Sweden and Austria following a consultative national referendum in 1994.",
      explanationFi = "Suomi liittyi Euroopan unioniin 1. tammikuuta 1995 yhdessä Ruotsin ja Itävallan kanssa kansanäänestyksen jälkeen."
    ),
    Question(
      id = "hist_06",
      topic = Topic.HISTORY_INDEPENDENCE,
      questionEn = "Who was the military leader and 6th President of Finland regarded as a national figure of independence and defense?",
      questionFi = "Kuka oli Suomen marsalkka ja 6. presidentti, jota pidetään maamme puolustuksen keskeisenä johtajana?",
      optionsEn = listOf("Carl Gustaf Emil Mannerheim", "Urho Kekkonen", "Risto Ryti", "Tarja Halonen"),
      optionsFi = listOf("Carl Gustaf Emil Mannerheim", "Urho Kekkonen", "Risto Ryti", "Tarja Halonen"),
      correctIndex = 0,
      explanationEn = "Marshal of Finland C.G.E. Mannerheim led the Finnish defense forces during the Winter War and Continuation War, and later served as President (1944–1946).",
      explanationFi = "Suomen marsalkka C.G.E. Mannerheim toimi puolustusvoimien ylipäällikkönä sotavuosina ja tasavallan presidenttinä 1944–1946."
    ),

    // Topic 4: Geography & Environment
    Question(
      id = "geo_01",
      topic = Topic.GEOGRAPHY_NATURE,
      questionEn = "What does Everyman's Right (Jokamiehenoikeus) allow in Finnish nature?",
      questionFi = "Mitä Jokamiehenoikeus sallii Suomen luonnossa?",
      optionsEn = listOf(
        "Felling trees and lighting open campfires anywhere without permission",
        "Walking, skiing, and picking wild berries and mushrooms freely in nature without causing harm",
        "Hunting any wild game without a license",
        "Driving motor vehicles on hiking trails"
      ),
      optionsFi = listOf(
        "Puiden kaatamisen ja avotulen teon minne tahansa ilman lupaa",
        "Liikkumisen jalan tai hiihtäen sekä marjojen ja sienien poimimisen luontoa vahingoittamatta",
        "Metsästyksen ilman lupia",
        "Moottoriajoneuvolla ajamisen retkeilyreiteillä"
      ),
      correctIndex = 1,
      explanationEn = "Everyman's Right grants everyone the freedom to roam on foot, cycle, ski, and forage wild berries and mushrooms, while respecting nature and privacy (pihapiiri).",
      explanationFi = "Jokamiehenoikeudet mahdollistavat luonnossa liikkumisen sekä luonnonmarjojen ja -sienien poimimisen, kunhan ei häiritse asutusta eikä vahingoita luontoa."
    ),
    Question(
      id = "geo_02",
      topic = Topic.GEOGRAPHY_NATURE,
      questionEn = "What is the capital and largest city of Finland?",
      questionFi = "Mikä on Suomen pääkaupunki ja suurin kaupunki?",
      optionsEn = listOf("Tampere", "Turku", "Helsinki", "Oulu"),
      optionsFi = listOf("Tampere", "Turku", "Helsinki", "Oulu"),
      correctIndex = 2,
      explanationEn = "Helsinki became the capital of Finland in 1812 and is the nation's political, economic, and cultural center.",
      explanationFi = "Helsingistä tuli Suomen pääkaupunki vuonna 1812, ja se on maan poliittinen, taloudellinen ja kulttuurinen keskus."
    ),
    Question(
      id = "geo_03",
      topic = Topic.GEOGRAPHY_NATURE,
      questionEn = "Approximately what percentage of Finland's land area is covered by forests?",
      questionFi = "Noin kuinka suuri osa Suomen maapinta-alasta on metsää?",
      optionsEn = listOf("About 25%", "About 50%", "Over 70%", "Over 95%"),
      optionsFi = listOf("Noin 25 %", "Noin 50 %", "Yli 70 %", "Yli 95 %"),
      correctIndex = 2,
      explanationEn = "Finland is the most forested country in Europe; roughly 75% of its total land area is covered by boreal pine, spruce, and birch forests.",
      explanationFi = "Suomi on Euroopan metsäisin maa: noin 75 % sen maapinta-alasta on metsien peitossa."
    ),
    Question(
      id = "geo_04",
      topic = Topic.GEOGRAPHY_NATURE,
      questionEn = "Which autonomous, demilitarized, Swedish-speaking island region is part of Finland?",
      questionFi = "Mikä itsehallinnollinen, demilitarisoitu ja ruotsinkielinen saariryhmä kuuluu Suomeen?",
      optionsEn = listOf("Gotland", "Åland Islands (Ahvenanmaa)", "Bornholm", "Svalbard"),
      optionsFi = listOf("Gotlanti", "Ahvenanmaa", "Bornholm", "Huippuvuoret"),
      correctIndex = 1,
      explanationEn = "The Åland Islands (Ahvenanmaa) have had autonomous, demilitarized status within Finland since 1921 with Swedish as the sole official language.",
      explanationFi = "Ahvenanmaa on Suomen itsehallinnollinen, demilitarisoitu maakunta, jonka ainoa virallinen kieli on ruotsi."
    ),
    Question(
      id = "geo_05",
      topic = Topic.GEOGRAPHY_NATURE,
      questionEn = "What is Finland's largest lake?",
      questionFi = "Mikä on Suomen suurin järvi?",
      optionsEn = listOf("Päijänne", "Inarijärvi", "Saimaa", "Oulujärvi"),
      optionsFi = listOf("Päijänne", "Inarijärvi", "Saimaa", "Oulujärvi"),
      correctIndex = 2,
      explanationEn = "Lake Saimaa in southeastern Finland is the largest lake in Finland and the fourth largest natural freshwater lake in Europe, famous for the Saimaa ringed seal.",
      explanationFi = "Suur-Saimaa on Suomen suurin ja Euroopan neljänneksi suurin luonnonjärvi, jossa elää uhanalainen saimaannorppa."
    ),
    Question(
      id = "geo_06",
      topic = Topic.GEOGRAPHY_NATURE,
      questionEn = "What natural phenomenon is experienced during summer in northern Finland where the sun does not set?",
      questionFi = "Mikä luonnonilmiö koetaan kesäisin Pohjois-Suomessa, kun aurinko ei laske lainkaan?",
      optionsEn = listOf(
        "Midnight Sun (Yötön yö)",
        "Northern Lights (Revontulet)",
        "Polar Night (Kaamos)",
        "Halo effect"
      ),
      optionsFi = listOf(
        "Yötön yö",
        "Revontulet",
        "Kaamos",
        "Haloilmiö"
      ),
      correctIndex = 0,
      explanationEn = "The Midnight Sun (Yötön yö) occurs north of the Arctic Circle during summer months when the sun stays continuously above the horizon.",
      explanationFi = "Yötön yö on ilmiö, jossa aurinko pysyy napapiirin pohjoispuolella yhtäjaksoisesti horisontin yläpuolella useiden viikkojen ajan."
    ),

    // Topic 5: Rights, Duties & Daily Life
    Question(
      id = "rd_01",
      topic = Topic.RIGHTS_DUTIES,
      questionEn = "Who has the duty of national defence (maanpuolustusvelvollisuus) in Finland under the Constitution?",
      questionFi = "Kenellä on Suomen perustuslain mukaan maanpuolustusvelvollisuus?",
      optionsEn = listOf(
        "Only professional soldiers in the army",
        "Every Finnish citizen",
        "Only male citizens between 18 and 30",
        "Only members of Parliament"
      ),
      optionsFi = listOf(
        "Vain palkatulla ammattisotilashenkilöstöllä",
        "Jokaisella Suomen kansalaisella",
        "Vain 18–30-vuotiailla miehillä",
        "Vain eduskunnan jäsenillä"
      ),
      correctIndex = 1,
      explanationEn = "Section 127 of the Constitution provides that every Finnish citizen is obligated to participate in national defence, while military service itself applies specifically to male citizens (voluntary for women).",
      explanationFi = "Perustuslain 127 § mukaan jokainen Suomen kansalainen on velvollinen osallistumaan isänmaan puolustukseen. Asevelvollisuus koskee miehiä, ja naisille se on vapaaehtoinen."
    ),
    Question(
      id = "rd_02",
      topic = Topic.RIGHTS_DUTIES,
      questionEn = "What is the general trial period (koeaika) maximum allowed in a new employment contract under Finnish law?",
      questionFi = "Mikä on työsopimuslain mukainen enimmäiskoeaika uuden työsuhteen alussa Suomessa?",
      optionsEn = listOf("1 month", "3 months", "6 months", "12 months"),
      optionsFi = listOf("1 kuukausi", "3 kuukautta", "6 kuukautta", "12 kuukautta"),
      correctIndex = 2,
      explanationEn = "Under the Employment Contracts Act, the probationary/trial period (koeaika) can be up to 6 months.",
      explanationFi = "Työsopimuslain mukaan koeaika voi olla enintään kuusi kuukautta työsuhteen alkaessa."
    ),
    Question(
      id = "rd_03",
      topic = Topic.RIGHTS_DUTIES,
      questionEn = "Are public demonstrations and peaceful assemblies permitted without prior government censorship?",
      questionFi = "Ovatko julkiset mielenosoitukset ja kokoontumiset sallittuja ilman ennakkosensuuria?",
      optionsEn = listOf(
        "Yes, freedom of assembly is guaranteed by the Constitution (notification to police is required for safety)",
        "No, they require official approval from the Ministry of the Interior",
        "Only during designated national holidays",
        "Only if organized by registered political parties"
      ),
      optionsFi = listOf(
        "Kyllä, kokoontumisvapaus on perustuslaillinen oikeus (poliisille tehdään ennakkoilmoitus turvallisuudesta)",
        "Ei, ne vaativat sisäministeriön erillisen luvan",
        "Vain virallisina kansallisina juhlapäivinä",
        "Vain rekisteröityjen puolueiden järjestäminä"
      ),
      correctIndex = 0,
      explanationEn = "Freedom of assembly is a protected fundamental right. Organizers simply file a peaceful notice with the police at least 24 hours in advance.",
      explanationFi = "Kokoontumisvapaus on perusoikeus. Yleisestä kokouksesta tehdään ilmoitus poliisille vähintään 24 tuntia ennen sen alkua järjestyksen turvaamiseksi."
    ),
    Question(
      id = "rd_04",
      topic = Topic.RIGHTS_DUTIES,
      questionEn = "What language requirement must an applicant generally fulfill to obtain Finnish citizenship?",
      questionFi = "Mikä kielitaitovaatimus hakijan on yleensä täytettävä saadakseen Suomen kansalaisuuden?",
      optionsEn = listOf(
        "Fluent C2 level in Finnish or Swedish",
        "Satisfactory oral and written skills (intermediate level B1 / YKI level 3) in Finnish or Swedish",
        "English fluency alone is sufficient",
        "Only basic A1 level greeting comprehension"
      ),
      optionsFi = listOf(
        "Täydellinen C2-tason kielitaito",
        "Tyydyttävä suullinen ja kirjallinen taito (B1 / YKI-taso 3) suomen tai ruotsin kielessä",
        "Pelkkä englannin kielen taito riittää",
        "Vain alkeistason A1 tervehdysten ymmärtäminen"
      ),
      correctIndex = 1,
      explanationEn = "Applicants generally need to prove satisfactory proficiency (CEFR B1 or YKI test level 3-4) in either Finnish or Swedish, or Finnish/Finland-Swedish Sign Language.",
      explanationFi = "Kansalaisuuden saaminen edellyttää yleensä tyydyttävää suomen tai ruotsin kielen suullista ja kirjallista taitoa (vähintään YKI-arvosana 3 eli B1-taso)."
    ),
    Question(
      id = "rd_05",
      topic = Topic.RIGHTS_DUTIES,
      questionEn = "Which of the following is considered an official duty of a person residing in Finland?",
      questionFi = "Mikä seuraavista on Suomessa asuvan lakisääteinen velvollisuus?",
      optionsEn = listOf(
        "Compulsory voting in all elections",
        "Paying taxes according to law and notifying address changes to the Digital and Population Data Services Agency (DVV)",
        "Mandatory membership in a trade union",
        "Attending state church services"
      ),
      optionsFi = listOf(
        "Pakollinen äänestäminen vaaleissa",
        "Veronmaksuvelvollisuus lain mukaan ja muuttoilmoitus Digi- ja väestötietovirastolle (DVV)",
        "Pakollinen ammattiliiton jäsenyys",
        "Valtionkirkon tilaisuuksiin osallistuminen"
      ),
      correctIndex = 1,
      explanationEn = "Residents are legally obligated to pay statutory taxes and file a notification of change of address to DVV within one week of moving. Voting is a right, not a legal duty.",
      explanationFi = "Lakisääteisiä velvollisuuksia ovat verojen maksaminen ja muuttoilmoituksen tekeminen DVV:lle viikon kuluessa muutosta. Äänestäminen on oikeus, ei velvollisuus."
    ),
    Question(
      id = "rd_06",
      topic = Topic.RIGHTS_DUTIES,
      questionEn = "In Finland, what is the role of the Parliamentary Ombudsman (Oikeusasiamies)?",
      questionFi = "Mikä on eduskunnan oikeusasiamiehen tehtävä Suomessa?",
      optionsEn = listOf(
        "To oversee that public authorities and civil servants observe the law and fulfill their duties",
        "To draft tax legislation for the Prime Minister",
        "To sentence criminal suspects in local courts",
        "To manage police patrol shifts"
      ),
      optionsFi = listOf(
        "Valvoa, että viranomaiset ja virkamiehet noudattavat lakia ja täyttävät velvollisuutensa",
        "Pääministerin verolakien luonnostelu",
        "Rikollisten tuomitseminen käräjäoikeudessa",
        "Poliisipartioiden työvuorojen järjestely"
      ),
      correctIndex = 0,
      explanationEn = "The Parliamentary Ombudsman ensures that courts and public officials respect human rights and comply with the law, handling citizen complaints impartially.",
      explanationFi = "Oikeusasiamies valvoo, että tuomioistuimet ja viranomaiset noudattavat lakia ja kunnioittavat perus- ja ihmisoikeuksia."
    )
  )

  fun getQuestionsForTopic(topic: Topic): List<Question> {
    return allQuestions.filter { it.topic == topic }
  }

  fun getQuickPracticeQuestions(count: Int = 10): List<Question> {
    return allQuestions.shuffled().take(count)
  }

  fun getFullExamQuestions(count: Int = 20): List<Question> {
    // Balanced selection across topics
    val perTopic = count / Topic.entries.size
    val selected = mutableListOf<Question>()
    for (topic in Topic.entries) {
      selected.addAll(getQuestionsForTopic(topic).shuffled().take(perTopic))
    }
    // Fill remaining if any
    val remaining = count - selected.size
    if (remaining > 0) {
      val leftOver = allQuestions.filterNot { selected.contains(it) }.shuffled().take(remaining)
      selected.addAll(leftOver)
    }
    return selected.shuffled()
  }

  fun getQuestionsByIds(ids: List<String>): List<Question> {
    val map = allQuestions.associateBy { it.id }
    return ids.mapNotNull { map[it] }
  }
}
