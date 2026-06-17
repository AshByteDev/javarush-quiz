package com.javarush.quiz.quest;

import com.javarush.quiz.model.Answer;
import com.javarush.quiz.model.GameResult;
import com.javarush.quiz.model.Question;

import java.util.HashMap;
import java.util.Map;

public class PirateQuest implements Quest {

    private final Map<String, Question> questions;
    private final String startStepId = "1";

    public PirateQuest() {
        questions = new HashMap<String, Question>();
        buildQuest();
    }

    @Override
    public Question getQuestion(String stepId) {
        return questions.get(stepId);
    }

    @Override
    public String getStartStepId() {
        return startStepId;
    }

    private void buildQuest() {
        Question q1 = new Question("1",
                "Утро на палубе «Чёрного Ястреба». Экипаж голоден, а в трюме осталось несколько бочек воды. "
                        + "На горизонте — испанский галеон, слева туманный остров, ветер почти стих. Ваш приказ?");
        q1.addAnswer(new Answer("Идти за галеоном — там золото и провизия", "2"));
        q1.addAnswer(new Answer("Отправиться на туманный остров", "3"));
        q1.addAnswer(new Answer("Бросить якорь и ждать попутного ветра", "4"));
        questions.put("1", q1);

        Question q2 = new Question("2",
                "Галеон поднял испанский флаг и готовит пушки. Матросы смотрят на вас с надеждой и страхом.");
        q2.addAnswer(new Answer("Поднять чёрный флаг и атаковать", "5"));
        q2.addAnswer(new Answer("Притвориться торговым судном", "6"));
        q2.addAnswer(new Answer("Развернуть корабль и уйти", "7"));
        questions.put("2", q2);

        Question q3 = new Question("3",
                "Остров ближе, чем казалось. У берега видны следы старой хижины и дымок в джунглях.");
        q3.addAnswer(new Answer("Отправить шлюпку в джунгли за провизией", "5"));
        q3.addAnswer(new Answer("Исследовать пещеру у скалы", "6"));
        q3.addAnswer(new Answer("Зайти в рыбацкую деревню", "7"));
        questions.put("3", q3);

        Question q4 = new Question("4",
                "Штиль длится второй день. Матросы ворчат, крысы грызут канаты, а запасов всё меньше.");
        q4.addAnswer(new Answer("Устроить розыгрыш рома из трюма", "5"));
        q4.addAnswer(new Answer("Собрать всех на палубе и поговорить", "6"));
        q4.addAnswer(new Answer("Наказать зачинщика плетью", "7"));
        questions.put("4", q4);

        Question q5 = new Question("5",
                "Сумерки. Старый штурман Билли шепчет, что впереди — подводные рифы, которых нет на карте.");
        q5.addAnswer(new Answer("Идти прямо — риск оправдан", "8"));
        q5.addAnswer(new Answer("Обойти рифы с северной стороны", "9"));
        q5.addAnswer(new Answer("Остановить корабль и ждать рассвета", "10"));
        questions.put("5", q5);

        Question q6 = new Question("6",
                "Ночь. За бортом слышен шум — то ли волны, то ли чужие вёсла в темноте.");
        q6.addAnswer(new Answer("Спустить людей с факелами разведать", "8"));
        q6.addAnswer(new Answer("Сделать залп из пушки в темноту", "9"));
        q6.addAnswer(new Answer("Запереть люки и не отвечать", "10"));
        questions.put("6", q6);

        Question q7 = new Question("7",
                "На горизонте появился дым — ещё один корабль. Экипаж спорит: друг это или погоня.");
        q7.addAnswer(new Answer("Поднять все паруса и идти навстречу", "8"));
        q7.addAnswer(new Answer("Спрятаться за скалами у берега", "9"));
        q7.addAnswer(new Answer("Подать сигнал дружбы флагами", "10"));
        questions.put("7", q7);

        Question q8 = new Question("8",
                "Рассвет. Впереди узкий пролив — последний шанс принять решение до того, как враг настигнет.");
        q8.addAnswer(new Answer("Штурмовать в лоб — полный ход!", GameResult.LOSE,
                "Корабль сел на рифы. «Чёрный Ястреб» затонул вместе с мечтами о славе."));
        q8.addAnswer(new Answer("Использовать хитрость и зайти с подветренной стороны", "11"));
        q8.addAnswer(new Answer("Отступить в открытое море", GameResult.NEUTRAL,
                "Вы ушли от боя. Корабль цел, но экипаж разочарован — сокровища остались чужими."));
        questions.put("8", q8);

        Question q9 = new Question("9",
                "Утро. Впереди тихая бухта с пальмами. Вдали видны амбары и лодки рыбаков.");
        q9.addAnswer(new Answer("Войти в бухту под белым флагом", "11"));
        q9.addAnswer(new Answer("Высадить дозор и ждать на якоре", "12"));
        q9.addAnswer(new Answer("Отплыть прочь, пока нас не заметили", GameResult.NEUTRAL,
                "Вы не рискнули. Корабль в безопасности, но голод никуда не делся."));
        questions.put("9", q9);

        Question q10 = new Question("10",
                "День тянется медленно. Ветер не меняется, а в трюме заканчивается последняя провизия.");
        q10.addAnswer(new Answer("Дождаться перемены погоды", GameResult.LOSE,
                "Штиль не кончился. Матросы подняли мятеж, и вас сняли с капитанского мостика."));
        q10.addAnswer(new Answer("Рискнуть и идти вперёд, несмотря на опасность", "11"));
        q10.addAnswer(new Answer("Сменить курс на юг, к торговым путям", "12"));
        questions.put("10", q10);

        Question q11 = new Question("11",
                "В каюте нашли старую карту с крестом и записку: «Клад капитана Моргана».");
        q11.addAnswer(new Answer("Открыть тайник в каюте — вдруг карта настоящая", "13"));
        q11.addAnswer(new Answer("Допросить пленника, если он есть на борту", "14"));
        q11.addAnswer(new Answer("Отправить разведчиков на берег", "14"));
        questions.put("11", q11);

        Question q12 = new Question("12",
                "Местные жители предлагают сделку: провизия в обмен на что-то ценное.");
        q12.addAnswer(new Answer("Купить еду за серебро из трюма", GameResult.WIN,
                "Сделка удалась! Экипаж накормлен, корабль снова готов к плаванию. Небольшая победа капитана."));
        q12.addAnswer(new Answer("Украсть провизию из амбара ночью", "13"));
        q12.addAnswer(new Answer("Договориться с вождём деревни", "15"));
        questions.put("12", q12);

        Question q13 = new Question("13",
                "Карта оказалась настоящей — она ведёт к старой пещере в глубине острова.");
        q13.addAnswer(new Answer("Идти по карте в пещеру", "15"));
        q13.addAnswer(new Answer("Проверить карту — вдруг это ловушка", GameResult.LOSE,
                "Карта была подделкой. Вас заманили в засаду испанских солдат."));
        q13.addAnswer(new Answer("Сжечь карту и больше не думать о кладе", GameResult.NEUTRAL,
                "Вы решили не гнаться за легендами. Корабль ушёл в открытое море."));
        questions.put("13", q13);

        Question q14 = new Question("14",
                "Пленник оказался бывшим боцманом Моргана. Он знает, где зарыт клад.");
        q14.addAnswer(new Answer("Заставить его вести к кладу", "15"));
        q14.addAnswer(new Answer("Держать его в кандалах на корабле", GameResult.LOSE,
                "Пленник сбежал ночью и привёл солдат. Вас схватили."));
        q14.addAnswer(new Answer("Отпустить за мешок монет", GameResult.NEUTRAL,
                "Вы отпустили его. Клад так и остался легендой, но вы свободны."));
        questions.put("14", q14);

        Question q15 = new Question("15",
                "Тропа ведёт вглубь острова. Впереди — болото слева и горная тропа справа.");
        q15.addAnswer(new Answer("Идти через болото — короче", "16"));
        q15.addAnswer(new Answer("Идти по горной тропе", "17"));
        q15.addAnswer(new Answer("Разбить лагерь и отдохнуть", GameResult.LOSE,
                "Ночью на лагерь напали. Корабль остался без капитана."));
        questions.put("15", q15);

        Question q16 = new Question("16",
                "Болото позади. Старый дуб с вырезанным якорем — метка на карте.");
        q16.addAnswer(new Answer("Раскопать землю под дубом", "18"));
        q16.addAnswer(new Answer("Искать вход в скале рядом", "18"));
        q16.addAnswer(new Answer("Вернуться на корабль с пустыми руками", GameResult.NEUTRAL,
                "Вы не нашли клад, но команда жива. Иногда это тоже победа."));
        questions.put("16", q16);

        Question q17 = new Question("17",
                "Горная тропа обрывается над пропастью. Через неё перекинут старый канат.");
        q17.addAnswer(new Answer("Пройти по канату — клад близко", "18"));
        q17.addAnswer(new Answer("Обойти пропасть долгим путём", "19"));
        q17.addAnswer(new Answer("Развернуться — слишком опасно", GameResult.NEUTRAL,
                "Вы не стали рисковать жизнями ради сомнительного клада."));
        questions.put("17", q17);

        Question q18 = new Question("18",
                "Сундук найден! Золото блестит в свете факелов. Экипаж затаил дыхание.");
        q18.addAnswer(new Answer("Забрать всё золото и бежать к кораблю", GameResult.WIN,
                "Вы вывезли клад! «Чёрный Ястреб» уходит с полными трюмами. Легенда о вас разойдётся по морям!"));
        q18.addAnswer(new Answer("Взять половину и уйти тихо", GameResult.WIN,
                "Умный капитан берёт достаточно, чтобы разбогатеть, и не привлекает лишнего внимания."));
        q18.addAnswer(new Answer("Раздать золото экипажу и остаться свободными пиратами", GameResult.NEUTRAL,
                "Вы не стали королями, но стали семьёй. Корабль уходит в закат — свободные и довольные."));
        questions.put("18", q18);

        Question q19 = new Question("19",
                "Долгий путь привёл к испанскому форту. Внутри, говорят, хранят ещё один тайник.");
        q19.addAnswer(new Answer("Атаковать форт с моря", GameResult.LOSE,
                "Пушки форта разорвали «Чёрный Ястреб» на куски. Приключение окончено."));
        q19.addAnswer(new Answer("Подкупить часового у ворот", GameResult.WIN,
                "Серебро открыло ворота. Вы унесли тайник и исчезли в ночи, как настоящие пираты."));
        q19.addAnswer(new Answer("Обменять карту на свободный проход", GameResult.NEUTRAL,
                "Вас пропустили, но клада вы не коснулись. Зато корабль цел и команда с вами."));
        questions.put("19", q19);
    }
}
