(deftemplate mieszkanie
   (slot id (type INTEGER))
   (slot metraz (type INTEGER))
   (slot pokoje (type INTEGER))
   (slot garaz (type SYMBOL))
   (slot cena (type INTEGER))

   (slot score (type INTEGER) (default 0))

   (slot metraz_done (type SYMBOL) (default FALSE))
   (slot pokoje_done (type SYMBOL) (default FALSE))
   (slot garaz_done (type SYMBOL) (default FALSE))
   (slot cena_done (type SYMBOL) (default FALSE))
)

(deftemplate preferencje
   (slot min_metraz (type INTEGER))
   (slot max_metraz (type INTEGER))
   (slot pokoje (type INTEGER))
   (slot garaz (type SYMBOL))
   (slot min_cena (type INTEGER))
   (slot max_cena (type INTEGER))
)

(deftemplate waga
   (slot cecha (type SYMBOL))
   (slot wartosc (type INTEGER))
)