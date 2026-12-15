(ns armstrong-numbers)

(defn npow [base n]
  (reduce *' (repeat n base))
  )

(defn create-armstrong [num]
  (let [digits (str num)
        n (count digits)]
  (->> digits
    (mapv #(npow (Character/digit % 10) n))
    (reduce +')
    )
  ))

(defn armstrong?
  "Returns true if the given number is an Armstrong number;
  otherwise, it returns false."
  [num]
  (= num (create-armstrong num))
  )
