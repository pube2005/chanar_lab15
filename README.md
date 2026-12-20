# Лаборатори 15 — Git workflow, PR review ба CI

**П.Пүрэвдаш · B232270144**
F.CSA313 — Программ хангамжийн чанарын баталгаа ба тест · 2026 оны намар · Ганцаарчилсан хувилбар

## Ажлын орчин

[Java, Maven-ийн хувилбар](results/versions.txt)

```text
openjdk version "17.0.21.1" 2026-11-17
OpenJDK Runtime Environment Temurin-17.0.21.1+2 (build 17.0.21.1+2)
OpenJDK 64-Bit Server VM Temurin-17.0.21.1+2 (build 17.0.21.1+2, mixed mode, sharing)
Apache Maven 3.9.11 (3e54c93a704957b63ee3494413a2b544fd3d825b)
Maven home: C:\2026-2027 sem-1\programm hangamj chanar\lab15\apache-maven-3.9.11
Java version: 17.0.21.1, vendor: Eclipse Adoptium, runtime: C:\2026-2027 sem-1\programm hangamj chanar\lab15\jdk-17.0.21.1+2
Default locale: en_US, platform encoding: Cp1252
OS name: "windows 11", version: "10.0", arch: "amd64", family: "windows"
```

JDK 17 болон Maven ашиглан төслийн үндсэн хавтсаас `mvn -B verify` ажиллуулна. [Эхний шалгалтаар](results/mvn-verify-start.txt) 4 тест тэнцэж, Checkstyle зөрчил илрүүлээгүй бөгөөд хамралт босго давсан.

## 1. Үндсэн салбарын хамгаалалт

[Protect main дүрэм](https://github.com/pube2005/chanar_lab15/rules) үндсэн салбар болох `main` дээр идэвхтэй.

- Өөрчлөлт бүр pull request-ээр орно. Ганцаарчилсан хувилбарт шаардлагатай зөвшөөрлийн тоо 0.
- GitHub Actions-ийн `build` амжилттай дууссан, feature салбар нь `main`-ийн сүүлийн өөрчлөлтийг авсан байх ёстой.
- Force push болон салбар устгахыг хориглосон. Дүрмийг тойрох эрхтэй хэрэглэгч байхгүй.

README-д туршилтын мөр нэмээд шууд push хийхэд GitHub [дараах хариуг](results/direct-push-rejected.txt) өгсөн.

```text
remote: error: GH013: Repository rule violations found for refs/heads/main.
remote: - Changes must be made through a pull request.
remote: - Required status check "build" is expected.
```

## 2–3. Үржих, хуваах үйлдэл ба кодын review

[PR #1](https://github.com/pube2005/chanar_lab15/pull/1) дээр `multiply`, `divide` болон 8 тест нэмсэн. Хуваагчийн −1, 0, 1 утгуудыг шалгаж, −7 / 2 үйлдэл −3 буцаахыг баталгаажуулсан. [Эхний хувилбар](results/mvn-verify-pr1.txt) болон [засварын дараах хувилбар](results/mvn-verify-pr1-review.txt) тус бүрд 12 тест тэнцсэн.

[AI review](review-ai.md)-ийн хоёр саналыг [өөрийн review](https://github.com/pube2005/chanar_lab15/pull/1#pullrequestreview-6430979239) дээр авч үзэж, [67173f1](https://github.com/pube2005/chanar_lab15/pull/1/commits/67173f13da29af6dfe7cede04869a509d5eb2768) commit-д зассан.

| Олдвор | Checklist-ийн чиглэл | Авторын хариу |
|---|---|---|
| [Хуваагч тэг үед гарах алдааг тайлбарлаагүй](https://github.com/pube2005/chanar_lab15/pull/1#discussion_r4993660701) | Уншигдах байдал | Зөвшөөрсөн. Методыг дуудахад ямар алдаа гарахыг Javadoc-д `@throws`-оор тодорхойлов. |
| [Тест зөвхөн алдааны төрлийг шалгасан](https://github.com/pube2005/chanar_lab15/pull/1#discussion_r4993666744) | Тестүүд | Зөвшөөрсөн. Мессеж өөрчлөгдвөл тест илрүүлэхийн тулд `getMessage()`-ийг «0-д хуваах боломжгүй» утгатай харьцуулав. |

## 4. Хувь бодох функц ба CI-ийн гурван үе шат

[PR #2](https://github.com/pube2005/chanar_lab15/pull/2) дээр `percentOf(a, b)` нь a тоо b тооны хэдэн хувь болохыг бодно. Даалгаврын дагуу b тэг үед 0 буцаана.

| Commit ба локал лог | GitHub Actions | Гол үр дүн |
|---|---|---|
| [6fa7cc8 · Анхны хувилбар](results/pr2-1-checkstyle.txt) | [Checkstyle дээр унав](https://github.com/pube2005/chanar_lab15/actions/runs/50644923283) | `You have 6 Checkstyle violations.` |
| [fcfe127 · Хэв маягийг засав](results/pr2-2-coverage.txt) | [JaCoCo дээр унав](https://github.com/pube2005/chanar_lab15/actions/runs/50645014916) | `lines covered ratio is 0.70, but expected minimum is 0.80` |
| [c2ff1fe · Гурван тест нэмэв](results/pr2-3-green.txt) | [Бүх шалгалт тэнцэв](https://github.com/pube2005/chanar_lab15/actions/runs/50645112089) | `Tests run: 15, Failures: 0, Errors: 0, Skipped: 0` · `All coverage checks have been met.` |

Эхний хувилбарт `Percent_Of` нэр нэг, хаалтгүй `if` нэг, `*` болон `/` операторын хоёр талд зай дутсан нь дөрвөн зөрчил үүсгэсэн. Maven-ийн `validate` шатанд Checkstyle унахад дараагийн `initialize`, `test`, `verify` шатууд ажиллаагүй. Иймээс JaCoCo-ийн агент ч эхлээгүй бөгөөд эхний логт JaCoCo-ийн мөр байхгүй.

Хоёр дахь хувилбарт хуучин 12 тест бүгд тэнцсэн ч шинэ гурван мөрийг ажиллуулаагүй. [Эцсийн review](https://github.com/pube2005/chanar_lab15/pull/2#pullrequestreview-6431042237) хийх үед локал JaCoCo тайланд хэмжсэн 10 мөр бүгд хамрагдсан (100%). Сүүлийн хувилбарт 1 нь 8-ын 12.5% болох, хуваагч тэг үед 0 буцаах, хоёр утга хоёулаа `Integer.MAX_VALUE` үед 100% гарахыг шалгасан.

## Дүгнэлт

Эхний PR дээр 12 тест тэнцсэн ч тэгээр хуваахад гарах алдааны тайлбар дутуу байв. Мөн алдааны мессеж өөрчлөгдвөл хуучин тест анзаарахгүйг review-ээр илрүүлсэн. Checkstyle хоёр операторын орчимд дутсан зайг дөрвөн тусдаа зөрчил болгон заасан. JaCoCo ажилласан мөрийн хувийг шалгалт бүрд ижил босготой харьцуулдаг тул тест тэнцсэн ч хамралт 70% болсныг илрүүлсэн. Хэв маяг, тестийн өөрчлөлтийг тусад нь оруулснаар аль засвар ямар үр дүн өгснийг шалгахад хялбар байлаа. Энэ туршилтаар жижиг өөрчлөлт бүрийн хариуг шууд авч дараагийн засвараа сонгох давуу тал харагдав. Курсын төсөлдөө функц бүрийг тесттэй нь жижиг PR болгон оруулж, нэгтгэхээс өмнө CI болон кодын review хоёуланг ашиглахаар төлөвлөж байна.

## Нэмэлт даалгавар — AI болон өөрийн review-ийн харьцуулалт

[PR #1-ийн анхны өөрчлөлтийг](https://github.com/pube2005/chanar_lab15/commit/4b6a049) [зургаан чиглэлээр шалгасан AI review](review-ai.md)-д хоёр санал гарсан. Ганцаараа ажилласан тул хамтрагчийн хараат бус үнэлгээ байхгүй. [Өөрийн review](https://github.com/pube2005/chanar_lab15/pull/1#pullrequestreview-6430979239)-д AI-ийн жишээг ашигласан.

| Чиглэл | AI-ийн олдвор | Өөрийн review | Шалгасан баримт, үнэлгээ |
|---|---|---|---|
| Тестүүд | Алдааны мессеж буруу болсон ч тест тэнцэнэ. | [Мессежийг давхар шалгах санал](https://github.com/pube2005/chanar_lab15/pull/1#discussion_r4993666744) | Мессежийг солиход анхны тест тэнцэж, зассан тест унасан. Үндэслэлтэй. |
| Уншигдах байдал | Хуваагч тэг үед гарах алдааг Javadoc-д заагаагүй. | [Алдааны төрлийг тайлбарлах санал](https://github.com/pube2005/chanar_lab15/pull/1#discussion_r4993660701) | Анхны тайлбарт зөвхөн бүхэл хуваалтын дүрэм байсан. [Засварт](https://github.com/pube2005/chanar_lab15/commit/67173f1) `@throws IllegalArgumentException` нэмсэн. Үндэслэлтэй. |

### Олдворыг шалгасан арга

`4b6a049` болон `67173f1` хувилбарын тусдаа хуулбаруудад зөвхөн `divide`-ийн алдааны мессежийг `Test message` болгон сольж, `mvn -o -B test` ажиллуулав. [Туршилтын логийн хэсэг](results/ai-message-check.txt)-т эхний хувилбарт 12 тест тэнцэж, дараагийн хувилбарт 12-оос зөвхөн `divideByZeroThrows` унасныг харуулав. Репо дахь кодын мессежийг өөрчлөөгүй.

**Худал дохионы эзлэх хувь** = үндэслэлгүй олдворын тоо / AI-ийн нийт олдворын тоо × 100 = **0 / 2 × 100 = 0%**.

### Харьцуулалтын дүгнэлт

AI-ийн хоёр санал хоёулаа анхны кодоор батлагдсан тул худал дохионы эзлэх хувь лекц 15-д дурдсан ойролцоогоор 25%-аас 25 нэгж хувиар бага гарлаа. Хоёрхон олдвортой энэ жишээнд ганц санал үндэслэлгүй байсан бол үзүүлэлт 50% болох байв. Ийм жижиг түүврээр AI-ийн нийтлэг нарийвчлалыг дүгнэх боломжгүй. Өөрийн review-д AI-ийн саналыг ашигласан учраас хоёр талын олдвор давхцсан нь тэдгээрийг бие даан илрүүлснийг батлахгүй. Харин алдааны мессежийг зориуд сольсон туршилт нь шинэ шалгалт яг ямар өөрчлөлтийг илрүүлдгийг харууллаа.
