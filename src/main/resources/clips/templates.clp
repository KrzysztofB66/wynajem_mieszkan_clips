(deftemplate mieszkanie
   (slot id (type INTEGER))
   (slot metraz (type INTEGER))
   (slot pokoje (type INTEGER))
   (slot garaz (type SYMBOL))
   (slot cena (type INTEGER))
)

(deftemplate preferencje
   (slot min_metraz (type INTEGER))
   (slot max_metraz (type INTEGER))
   (slot pokoje (type INTEGER))
   (slot garaz (type SYMBOL))
   (slot min_cena (type INTEGER))
   (slot max_cena (type INTEGER))
)

(deftemplate attribute
   (slot name)
   (slot value)
   (slot certainty)
)