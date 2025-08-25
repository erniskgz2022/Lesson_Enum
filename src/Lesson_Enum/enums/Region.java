package Lesson_Enum.enums;

public enum Region {
    CHUY {
        @Override
        public String featuresOfRegions() {
            return CHUY + " -> Бурана мунарасы бар";
        }
    },
    TALAS {
        @Override
        public String featuresOfRegions() {
            return TALAS + " -> Манастын күмбөзү бар";
        }
    },
    NARYN {
        @Override
        public String featuresOfRegions() {
            return NARYN + " -> Ташрабат сарайы бар";
        }
    },
    YSSYK_KOL {
        @Override
        public String featuresOfRegions() {
            return YSSYK_KOL + " -> Ысык көлү бар";
        }
    },
    JALALABAD {
        @Override
        public String featuresOfRegions() {
            return JALALABAD + " -> Сары челек көлү бар";
        }
    },
    OSH {
        @Override
        public String featuresOfRegions() {
            return OSH + " -> Сулайман тоосу бар";
        }
    },
    BATKEN {
        @Override
        public String featuresOfRegions() {
            return BATKEN + " -> Өрүк зарлуу өрүктөрү бар";
        }
    };


    public abstract String featuresOfRegions();

}
