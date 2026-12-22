//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Announcement maybachAnnouncement = new Announcement(
                "Mercedes-Maybach EQS 680 4MATIC SUV, 118 kWh, 2024 il, 16 750 km",
                297500.0,
                "Baku",
                "Mercedes-Benz",
                "EQS 680 4MATIC SUV",
                2024,
                "Offroader / SUV, 5 qapi",
                "Qara",
                "118 kWh / 658 a.g. / Elektro",
                16750,
                "Avtomat (Reduktor)",
                "Tam",
                true,
                4,
                "Vurugu yoxdur",
                "Avtomobil haqqında daha ətraflı məlumat almaq və yaxından tanış olmaq üçün Sizi Bakı şəh.,Babək pr. 1145 ünvanında yerləşən satış mərkəzimizə dəvət edirik"
        );

        System.out.println(maybachAnnouncement);

        Announcement bmwCar = new Announcement(
                "BMW X5, 4.4 L, 2024 il, 59 000 km",
                235000.0,
                "Baku",
                "BMW",
                "X5",
                2024,
                "Offroader / SUV, 5 qapi",
                "Ag",
                "4.4 L / 530 a.g. / Benzin",
                59000,
                "Avtomat (AT)",
                "Tam",
                false,
                5,
                "Vurugu yoxdur",
                "BMW X5 M60i 2024 MİLD-HİBRİD !\n" +
                        "RESPUBLİKADA 1 DƏNƏ !\n" +
                        "———————————————————\n" +
                        "Head-Up Display – ön şüşədə sürət və məlumat göstəricisi\n" +
                        "Bowers & Wilkins Diamond Surround Premium Audio System – 20 dinamik, 3D Surround Sound.”"
        );

        System.out.println(bmwCar);
    }
}