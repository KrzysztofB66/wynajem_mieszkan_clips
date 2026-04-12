(deftemplate mieszkanie
   (slot id)
   (slot miasto)
   (slot cena)
   (slot pokoje)
   (slot dopasowane (default FALSE))
)

(deftemplate preferencje
   (slot miasto)
   (slot max_cena)
   (slot min_pokoje)
)

(deftemplate oferta
   (slot mieszkanie_id)
   (slot parking (default FALSE))
   (slot balkon (default FALSE))
   (slot premium (default FALSE))
   (slot cena_koncowa)
   (slot combo_id (default -1))
)