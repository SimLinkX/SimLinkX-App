[English](../en/faq.md) · [فارسی](../fa/faq.md) · [Türkçe](../tr/faq.md)

# Sorular ve yanıtlar

SimLinkX'te sık görülen sorunlar ve adım adım çözümleri.

## Kurulum

<a id="denied"></a>

### SimLinkX'i varsayılan telefon uygulaması yaparken “App was denied access” hatası çıkıyor veya SimLinkX gri görünüyor

Yeni Android sürümleri, mağaza yerine web sitesinden yüklenen uygulamalarda bunu engeller. Yalnızca SimLinkX için bir kez izin verebilirsiniz.

1. SimLinkX'te varsayılan telefon uygulaması düğmesine dokunun. “App was denied access” iletisi çıkınca kapatın. Android sonraki adımı ancak bu ileti bir kez çıktıktan sonra gösterir.
2. Telefonun Ayarlar › Uygulamalar › SimLinkX sayfasını (Uygulama bilgisi) açın.
3. Üst köşedeki ⋮ menüsüne dokunup “Kısıtlanmış ayarlara izin ver” seçeneğini seçin. İstenirse PIN veya parmak iziyle onaylayın.
4. SimLinkX'e dönüp aynı düğmeye yeniden dokunun ve telefon uygulaması olarak SimLinkX'i seçin.

> Menüde bu seçenek yok mu? 1. adımı yineleyin ve hemen ardından Uygulama bilgisi sayfasını yeniden açın. Adlar üreticiye göre biraz değişir. Bunu yalnızca güvendiğiniz uygulamalar için yapın ve SimLinkX'i yalnızca resmî sitelerinden yükleyin.

<a id="restricted"></a>

### Android “Kısıtlanmış ayar” diyor

Yukarıdaki korumanın aynısıdır; örneğin Bildirim erişimini açarken çıkar.

1. Ayarlar › Uygulamalar › SimLinkX'i açın.
2. Üstteki ⋮ menüsünden “Kısıtlanmış ayarlara izin ver”i seçin.
3. Ayarı yeniden açın.

<a id="whydefault"></a>

### SimLinkX neden varsayılan telefon uygulaması olmalı?

Android aramaları yalnızca varsayılan telefon uygulamasının yönetmesine izin verir. Böylece iPhone'da yanıtlayıp kapatırsınız, Android telefon karanlık ve sessiz kalır. SIM'iniz, numaranız ve mesaj uygulamanız değişmez; Ayarlar › Uygulamalar › Varsayılan uygulamalar'dan istediğiniz an eskisine dönebilirsiniz.

<a id="wireless"></a>

### Kablosuz hata ayıklama nerede, nasıl eşleştiririm?

SimLinkX bunu arama sesini başlatmak için kullanır. Bilgisayar gerekmez.

1. Android telefonu Wi-Fi'a bağlayın.
2. Geliştirici seçenekleri yok mu? Ayarlar › Telefon hakkında'da Yapı numarasına 7 kez dokunun (Samsung: Telefon hakkında › Yazılım bilgileri).
3. SimLinkX'te arama sesi adımında Başlat'a dokunun. Kablosuz hata ayıklamayı açıp “Cihazı eşleme koduyla eşle”ye dokunun.
4. O pencereyi kapatmadan bildirimleri aşağı çekin ve 6 haneli kodu SimLinkX bildirimine yazın.

> Pencere her kapandığında kod değişir; kodu yazmadan çıkmayın.

<a id="wirelessfail"></a>

### Kablosuz hata ayıklama eşleşmiyor

1. Eşleştirirken Android telefondaki VPN'i kapatın. Sonra yeniden açabilirsiniz.
2. Wi-Fi açık ve bağlı olsun; yalnızca mobil veri yetmez.
3. Kablosuz hata ayıklamayı kapatıp açın, yeni kod alın ve hemen yazın.
4. Yine olmadı mı? Telefonu yeniden başlatıp tekrar deneyin.

> Android 8–10'da Kablosuz hata ayıklama yoktur: SimLinkX'te Ayarlar › Yardım ve tanılama › TCP hata ayıklama'yı kullanın. Bunun için USB kablolu bir bilgisayar gerekir ve telefon her yeniden başladığında yinelenir.

<a id="install"></a>

### Android APK'yı yüklememe izin vermiyor

Android, tarayıcı ilk kez uygulama yüklerken izin ister.

1. İndirilen dosyayı açın. Android sorunca Ayarlar'a dokunup tarayıcınıza yükleme izni verin ve geri dönün.
2. Play Protect sorarsa, sürdürmeden önce dosyanın simlinkx.app veya simlinkx.ir'den geldiğini doğrulayın.
3. Samsung'da Auto Blocker (Ayarlar › Güvenlik ve gizlilik) mağaza dışındaki her uygulamayı durdurur. Yükleme için kapatmak sizin kararınızdır; sonra yeniden açın.

> SimLinkX, Android 8 veya üzerini ister.

## Bağlantı

<a id="pair"></a>

### iPhone, Android telefonla eşleşmiyor

1. İki telefonda da Bluetooth'u açın ve yakın tutun.
2. Android'de iPhone eşleştirmeyi açıp kodu gösterin. Kod bir kez ve beş dakika çalışır; süresi dolduysa yenisini oluşturun.
3. Kodu iPhone Kamerası ile veya SimLinkX içinde tarayın.
4. iPhone'da Bluetooth ve Yerel Ağ izinlerini verin. Reddettiyseniz: iPhone Ayarlar › Uygulamalar › SimLinkX (eski iOS'ta Ayarlar › SimLinkX).

<a id="noconnect"></a>

### Eşleşmişti ama artık bağlanmıyor

1. SimLinkX'i iki telefonda da bir kez açın.
2. Bluetooth açık olsun; iki telefon aynı Wi-Fi'da ya da iPhone, Android'in hotspot'unda olsun.
3. Android'de SimLinkX pil ayarı: Kısıtlamasız.
4. iPhone'da SimLinkX'te Ayarlar › Sağlık kontrolü'nü çalıştırın; eksik olanı gösterir.
5. Son çare: yeni kodla Ayarlar › Yeniden eşleştir.

> Android uygulaması güncellendikten sonra iPhone'un dönmesi biraz sürebilir; iPhone'da SimLinkX'i açmak bağlar.

<a id="drops"></a>

### Bağlantı sürekli kopuyor

Çoğunlukla Android pil tasarrufu için uygulamayı durdurur ya da telefonlar ağ değiştirir.

1. Android: SimLinkX pil kullanımını Kısıtlamasız yapın. Samsung'da uyuyan uygulamalardan çıkarın; Xiaomi, Honor vb. telefonlarda otomatik başlatmaya izin verin.
2. Deneme için Pil Tasarrufu'nu kapatın.
3. Deneme için telefonları aynı odada tutun.
4. Deneme için iki telefonda da VPN'i kapatın.

> Sürüyor mu? İki telefondan da rapor gönderin, iki tarafı da görelim.

<a id="far"></a>

### Telefonlar uzaktayken çalışır mı?

Hayır. Telefonlar Bluetooth, ortak Wi-Fi veya Android'in hotspot'u üzerinden doğrudan konuşur; yakın olmaları gerekir. En iyi ses için Wi-Fi veya hotspot kullanın.

<a id="leftbehind"></a>

### Android telefonu geride bırakırsam iPhone'um haber verir mi?

Evet: Ayarlar › Telefon geride kaldı; başlangıçta kapalıdır. Bağlantı kesilir ve 5, 10 veya 30 dakika sonra geri gelmezse iPhone ve Apple Watch haber verir. Kapalı bir telefon da aynı görünür. SimLinkX konumunuzu kullanmaz.

> iPhone'da SimLinkX 1.0.14 veya üzeri gerekir. Şimdilik bu TestFlight sürümüdür; App Store sürümü daha sonra alır.

## Aramalar ve ses

<a id="noring"></a>

### iPhone çalmıyor

1. SimLinkX'in Android'de varsayılan telefon uygulaması olduğunu ve iPhone'un Bağlı gösterdiğini denetleyin.
2. iPhone'da SimLinkX bildirimlerine izin verin; Odak ve sessiz modu denetleyin.
3. SimLinkX'i iPhone'da yukarı kaydırarak kapatmayın: iOS arka planda yapabileceklerini kısıtlar.
4. iPhone'un interneti olsun: arama için uyanmasına yardım eder.

<a id="nosound"></a>

### Arama bağlanıyor ama ses yok

1. Android'de SimLinkX'i açın: Arama sesi altındaki her satır yeşil olmalı. Duran bir şey varsa oradaki düğmeye dokunun.
2. İki telefonu aynı Wi-Fi'a ya da iPhone'u Android'in hotspot'una bağlayın.
3. Ne çalma tonu ne de ses var mı? iPhone'da SimLinkX'i kapatın (yukarı kaydırarak), yeniden açın ve aramayı yineleyin.
4. Bluetooth kulaklık olmadan bir arama deneyin.
5. iPhone'da Ayarlar › Aramalar ve ses'te ses testini çalıştırın.

> Aramayı her zaman Android telefonda sürdürebilirsiniz.

<a id="soundstays"></a>

### Uygulama arama sesinin bu telefonda kaldığını söylüyor. Neden?

Çoğu Android 11 veya 12 kullanan bazı telefonlar, hiçbir uygulamanın arama sesini almasına izin vermez. SimLinkX önce bildiği bütün yolları dener. Hepsi reddedilirse konuşmayı kaybetmemeniz için aramayı Android telefona geri verir.

1. Android telefondan yanıtlayın ve konuşun. Çalma, mesajlar, kişiler ve arama listesi iPhone'da çalışmaya devam eder.
2. Üretici telefon için yazılım güncellemesi sunuyorsa yükleyin. SimLinkX güncellemeden sonra yeniden dener.

> Telefonun günlüğünü Ayarlar › Geliştirmemize yardım edin bölümünden bize gönderin. Hangi yolun reddedildiği orada görünür.

<a id="oneway"></a>

### Karşı tarafı duyuyorum ama o beni duymuyor

1. iPhone'da SimLinkX'e mikrofon izni verin.
2. Aramada Sessiz'in kapalı olduğunu denetleyin.
3. Android'de Ayarlar › Arama sesi › ses gönderme yolunu Otomatik'te bırakın.
4. iPhone'da ses testini çalıştırın (Ayarlar › Aramalar ve ses).

> Bazı Android modelleri uygulamanın telefon görüşmesine ses göndermesine izin vermez. O zaman iPhone'da yanıtlar ve duyarsınız ama Android telefondan konuşmanız gerekir. Desteklenen telefonlar sayfası her model için bildirileni gösterir.

<a id="restart"></a>

### Telefon yeniden başlayınca arama sesi duruyor

Yeniden başlatma, SimLinkX'in arama sesini taşıyan bölümünü kapatır.

1. SimLinkX Ayarlar'da “Yeniden başlatmadan sonra arama sesini başlat”ı açın.
2. Yeniden başlattıktan sonra telefonu birkaç saniye Wi-Fi'a bağlayın; SimLinkX sesi kendisi başlatır.
3. Ya da Kablosuz hata ayıklamayı bir kez açıp SimLinkX'i açın.

> Android eşleştirmeyi unuttuysa SimLinkX yeniden eşleştirmenizi ister.

<a id="choppy"></a>

### Ses kesik, gecikmeli veya yankılı

1. Bluetooth yerine Wi-Fi veya Android'in hotspot'unu kullanın.
2. Telefonları birbirine ve yönlendiriciye yakın tutun.
3. Yankı için Android telefonu uzağınıza koyun ya da iPhone ile kulaklık kullanın.

## Mesajlar, kişiler ve dosyalar

<a id="latetext"></a>

### Mesajlar iPhone'a geç geliyor

Android telefon her mesaj için iPhone'u uyandırır. Bunun için bağlantı veya internet gerekir.

1. SimLinkX'i iPhone'da yukarı kaydırarak kapatmayın.
2. iPhone'da SimLinkX bildirimlerine izin verin ve çevrimiçi tutun.
3. Android'de SimLinkX pil kullanımını Kısıtlamasız yapın.
4. iPhone'da SimLinkX'i açmak bekleyen mesajları getirir.

<a id="sorting"></a>

### Mesajlar Kişisel, Kodlar, Banka ve Reklam olarak nasıl ayrılıyor?

iPhone'unuzda, gönderene ve kelimelere göre; hiçbir yere bir şey gönderilmez. Her mesaj Tümü altında kalır. Kategori yanlış mı? Konuşmaya basılı tutup Taşı'yı seçin. Ayarlar › Mesaj kategorileri'nde düğmeleri ve sessiz gelecek türleri seçersiniz; başlangıçta hiçbiri sessiz değildir.

> iPhone'da SimLinkX 1.0.14 veya üzeri gerekir. Şimdilik bu TestFlight sürümüdür; App Store sürümü daha sonra alır.

<a id="pinned"></a>

### Bir konuşmayı Mesajlar'ın üstünde tutabilir miyim?

Evet: basılı tutun veya yana kaydırın ve Sabitle'ye dokunun. Apple Watch aynı sırayı gösterir.

> iPhone'da SimLinkX 1.0.14 veya üzeri gerekir. Şimdilik bu TestFlight sürümüdür; App Store sürümü daha sonra alır.

<a id="names"></a>

### Kişi adları veya fotoğrafları eksik

1. Android'de SimLinkX'e Kişiler izni verin.
2. iPhone'da Ayarlar › Kişiler, aramalar ve SMS'i açıp Her şeyi yeniden eşitle'ye dokunun.
3. Fotoğraflar için Ayarlar › Kişi fotoğrafları'nı açıp iPhone kişilerine erişim verin.

<a id="files"></a>

### Fotoğraf veya dosyalar aktarılmıyor

Dosyalar yalnızca Wi-Fi üzerinden gider, Bluetooth'tan değil.

1. İki telefonu aynı Wi-Fi'a ya da iPhone'u Android'in hotspot'una bağlayın.
2. iPhone'da SimLinkX'e Yerel Ağ izni verin.
3. Alan telefonda SimLinkX'te Fotoğraf ve dosyalar'ı açın.

> Misafir ağları ve bazı herkese açık Wi-Fi'lar cihazları ayırır; orada hotspot kullanın.

## Windows

<a id="winjvm"></a>

### Windows “Failed to launch JVM” hatası veriyor veya hiçbir şey açılmıyor

Bu, 1.0.1 ve önceki sürümlerdeki bir hataydı. Java Access Bridge açık olan veya Windows kullanıcı adında Türkçe, Farsça ya da İngilizce dışı harfler bulunan bilgisayarlarda oluyordu. 1.0.2 sürümü ikisini de düzeltir.

1. 1.0.2 veya sonraki sürümün kurulum dosyasını simlinkx.app, simlinkx.ir veya GitHub sayfamızdan indirin.
2. Eski sürümün üzerine kurun. Eşleştirmeniz ve ayarlarınız kalır.
3. SimLinkX'i yeniden açın. Hata sürüyorsa siteden bize yazın ve Windows sürümünüzü belirtin.

> Microsoft Store sürümü, Microsoft'un incelemesinden sonra güncellenir.

<a id="wincamera"></a>

### Bilgisayarın kamerası kodu okuyor ama eşleştirme ilerlemiyor

Bu, Windows uygulaması 1.0.1'deki bir hataydı.

1. 1.0.2 veya sonraki sürümü eskisinin üzerine kurun.
2. Android'de yeni bir kod oluşturup kameraya yeniden gösterin.
3. Kamera yoksa: eşleştirme kodunu metin olarak kopyalayın veya resmini açın.

> Telefon ve bilgisayar aynı Wi-Fi'de olsun; birbirini bulamazlarsa VPN'i kapatın.

## Mac

<a id="macwhich"></a>

### SimLinkX hangi Mac’lerde çalışır?

Apple silicon işlemcili (M1 veya üzeri) ve macOS 13 veya üzeri Mac’lerde. Intel Mac’ler henüz desteklenmiyor.

1. Apple menüsünden Bu Mac Hakkında’yı açın.
2. Çip satırında Apple M1 veya üzeri yazmalı, macOS 13 veya üzeri olmalı.

> Mac uygulaması betadır. Eşleştirme, aramalar, mesajlar ve bildirimler Mac’te henüz gerçek bir telefonla denenmedi.

<a id="macfind"></a>

### Mac telefonumu bulmuyor veya kimse beni duymuyor

macOS yerel ağ ve mikrofon iznini bir kez sorar. İzin vermediyseniz uygulama bunları kullanamaz.

1. Sistem Ayarları › Gizlilik ve Güvenlik’i açın.
2. Mikrofon bölümünde, varsa (macOS 15 veya üzeri) Yerel Ağ bölümünde de SimLinkX’i açın.
3. SimLinkX’ten ⌘Q ile çıkıp yeniden açın.
4. Mac ile telefonu aynı Wi-Fi’de veya telefonun erişim noktasında tutun, VPN’i bir süreliğine kapatın.

> Kodu taramak için SimLinkX Kamera bölümünde de açık olmalı. Kodun ekran görüntüsünü de yapıştırabilirsiniz.

## Gizlilik ve destek

<a id="cut"></a>

### Uluslararası internet kesilince ne çalışır?

Aramalar, ses ve mesajlar Bluetooth veya Wi-Fi ile doğrudan cihazlarınız arasında gider; internet gerekmez.

1. Bluetooth'u açık, iki telefonu da aynı Wi-Fi veya erişim noktasında tutun; internet olmasa da olur.
2. SimLinkX'i iPhone'da yukarı kaydırarak kapatmayın. Apple sunucuları olmadan onu yalnızca Android telefonunuz uyandırabilir.
3. İndirme, bu yardım ve sorun bildirimi için simlinkx.ir'i kullanın. Sunucusu İran'dadır ve simlinkx.app olmadan çalışır.
4. Android uygulamasında güncelleme %0'da kalırsa dosyayı simlinkx.ir'den indirip mevcut sürümün üzerine kurun.

> Apple sunucularına ulaşılamıyorsa kapalı iPhone uygulaması çalmaz, Apple Watch sessiz kalabilir ve iPhone uygulaması yüklenemez veya güncellenemez.

<a id="private"></a>

### SimLinkX aramalarımı ve mesajlarımı okuyabilir mi?

Hayır. Arama sesi, mesajlar ve kişiler şifreli olarak doğrudan kendi cihazlarınız arasında gider. Sunucumuzdan yalnızca iPhone'u uyandıran kilitli bir bildirim geçer ve onu açamayız. Hesap, reklam ve izleyici yoktur.

<a id="lock"></a>

### SimLinkX'i Face ID ile kilitleyebilir miyim?

Evet: Ayarlar › Uygulama kilidi. SimLinkX hemen, 1 veya 5 dakika uzak kaldıktan sonra Face ID, Touch ID veya iPhone'un parolasını ister. Aramalar, bildirimler ve saat kilitsiz çalışır. Kilit açıkken bildirimler kimin yazdığını gösterir, metni göstermez; bunu kapatabilirsiniz. SimLinkX yüzünüzü veya parmağınızı hiçbir zaman görmez: iOS yalnızca evet veya hayır der.

> iPhone'da SimLinkX 1.0.14 veya üzeri gerekir. Şimdilik bu TestFlight sürümüdür; App Store sürümü daha sonra alır.

<a id="report"></a>

### Sorunum burada yok. Nasıl yardım alırım?

1. Sorunlu telefonda SimLinkX'te Sağlık kontrolü'nü çalıştırın.
2. Sorunu yineleyin ve hemen rapor gönderin: iPhone: Ayarlar › SimLinkX'i geliştirmek için kayıt gönder. Android: Ayarlar › Geliştirmemize yardım edin.
3. Ne yaptığınızı, ne olduğunu ve saati bir cümleyle yazın.

> Raporlarda telefon numarası, ad, mesaj metni veya anahtar yoktur.
