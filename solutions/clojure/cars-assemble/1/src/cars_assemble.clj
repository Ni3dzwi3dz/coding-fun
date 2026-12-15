(ns cars-assemble)

(defn get-success-rate [speed]
  (cond 
    (= speed 0) 0.0
    
    (and
      (> speed 0)
      (< speed 5)
    ) 1.0

    (and
      (> speed 4)
      (< speed 9)
      ) 0.9
    (= speed 9) 0.8
    (= speed 10) 0.77
    )
  )

(defn production-rate [speed]
  "Returns the assembly line's production rate per hour,
   taking into account its success rate"
  (* (* speed 221) (get-success-rate speed))
  )

(defn working-items [speed]
  "Calculates how many working cars are produced per minute"
  (int (/ (production-rate speed) 60))
  )

