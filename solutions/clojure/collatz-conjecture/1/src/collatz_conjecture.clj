(ns collatz-conjecture)

(defn col-step [number step]
  (cond 
    (= number 1) step
    (even? number) (col-step (/ number 2) (inc step))
    :else (col-step (inc (* 3  number)) (inc step))
    )
  )
    
     
    
(defn collatz
  "Returns the number of steps for num to reach 1
  according to the Collatz Conjecture."
  [num]
  (col-step num 0)
)
