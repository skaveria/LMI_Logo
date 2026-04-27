(ns lmi-logo-2d
  (:require [clojure.string :as str]))

(defn log [& xs] (apply println "[lmi-logo-2d.clj]" xs))

(defn fmt-num [n]
  (if (integer? n) (str n) (format "%.3f" (double n))))

(defn bool [x] (if x "true" "false"))

(defn v2 [[x y]]
  (str "[" (fmt-num x) ", " (fmt-num y) "]"))

(defn v3 [[x y z]]
  (str "[" (fmt-num x) ", " (fmt-num y) ", " (fmt-num z) "]"))

(defn points2 [pts]
  (str "[" (str/join ", " (map v2 pts)) "]"))

(defn indent [s]
  (->> (str/split-lines s)
       (map #(str "  " %))
       (str/join "\n")))

(defn block [head & body]
  (str head " {\n"
       (indent (str/join "\n" body))
       "\n}"))

(defn polygon [pts]
  (str "polygon(points=" (points2 pts) ");"))

(defn square [[w h] center?]
  (str "square([" (fmt-num w) ", " (fmt-num h)
       "], center=" (bool center?) ");"))

(defn circle [& {:keys [r fn] :or {fn 96}}]
  (str "circle(r=" (fmt-num r) ", $fn=" fn ");"))

(defn translate [xyz shape]
  (block (str "translate(" (v3 xyz) ")") shape))

(defn union [& shapes]
  (apply block "union()" shapes))

(defn difference [base & cutters]
  (apply block "difference()" base cutters))

(defn place-2d [[x y] shape]
  (translate [x y 0] shape))

(defn add2 [[x y] [dx dy]]
  [(+ x dx) (+ y dy)])

(defn turtle-path [moves]
  (vec (reductions add2 [0 0] moves)))

(defn move-up [n] [0 n])
(defn move-down [n] [0 (- n)])
(defn move-right [n] [n 0])
(defn move-left [n] [(- n) 0])
(defn move [x y] [x y])

;; ------------------------------------------------------------
;; unit grid
;; ------------------------------------------------------------

(def u 54)
(def letter-h 188)

(def l-w (+ u 136))
(def m-w (+ u 86 86 u))
(def i-w u)

(def gap-lm u)
(def gap-mi u)

(def l-x 0)
(def m-x (+ l-x l-w gap-lm))
(def i-x (+ m-x m-w gap-mi))
(def logo-w (+ i-x i-w))

(def cell-w (/ logo-w 2))
(def cell-h (* 4 u))
(def wall u)
(def center-divider u)

(def y-cons 0)
(def y-letters (+ cell-h u))

(def opening-y wall)
(def opening-h (- cell-h (* 2 wall)))

(def opening-w (- cell-w wall (/ center-divider 2)))
(def left-opening-x wall)
(def right-opening-x (+ cell-w (/ center-divider 2)))

(def left-dot-x (+ left-opening-x (/ opening-w 2)))
(def right-dot-x (+ cell-w (/ cell-w 2)))
(def dot-y (+ opening-y (/ opening-h 2)))

;; ------------------------------------------------------------
;; LMI letters
;; ------------------------------------------------------------

(def l-points
  (turtle-path
   [(move-up letter-h)
    (move-right u)
    (move-down (- letter-h u))
    (move-right (- l-w u))
    (move-down u)]))

(def m-points
  (turtle-path
   [(move-up letter-h)
    (move-right u)
    (move 86 (- 44 letter-h))
    (move 86 (- letter-h 44))
    (move-right u)
    (move-down letter-h)
    (move-left u)
    (move-up 100)
    (move -60 -100)
    (move-left u)
    (move -60 100)
    (move-down 100)]))

(def i-points
  (turtle-path
   [(move-up letter-h)
    (move-right u)
    (move-down letter-h)]))

;; ------------------------------------------------------------
;; 2D cons frame
;; ------------------------------------------------------------

(defn square-2d [[w h]]
  (square [w h] false))

(defn cons-frame-2d []
  (difference
   (square-2d [logo-w cell-h])
   (translate [left-opening-x opening-y 0]
              (square-2d [opening-w opening-h]))
   (translate [right-opening-x opening-y 0]
              (square-2d [opening-w opening-h]))))

;; ------------------------------------------------------------
;; arrows
;; ------------------------------------------------------------

(defn right-arrow-2d-points [{:keys [shaft-l shaft-h head-l head-h]}]
  [[0 (/ shaft-h -2)]
   [shaft-l (/ shaft-h -2)]
   [shaft-l (/ head-h -2)]
   [(+ shaft-l head-l) 0]
   [shaft-l (/ head-h 2)]
   [shaft-l (/ shaft-h 2)]
   [0 (/ shaft-h 2)]])

(defn down-arrow-2d-points [{:keys [shaft-l shaft-h head-l head-h]}]
  [[(/ shaft-h -2) 0]
   [(/ shaft-h 2) 0]
   [(/ shaft-h 2) (- shaft-l)]
   [(/ head-h 2) (- shaft-l)]
   [0 (- (+ shaft-l head-l))]
   [(/ head-h -2) (- shaft-l)]
   [(/ shaft-h -2) (- shaft-l)]])

(def down-arrow-params
  {:shaft-l (+ 135 (/ u 2))
   :shaft-h u
   :head-l 70
   :head-h (* 2 u)})

(def right-head-l u)
(def right-shaft-end-x (+ logo-w u))

(def right-arrow-params
  {:shaft-l (- right-shaft-end-x right-dot-x)
   :shaft-h u
   :head-l right-head-l
   :head-h (* 2 u)})

(def logo-params
  {:l-pos [l-x y-letters]
   :m-pos [m-x y-letters]
   :i-pos [i-x y-letters]

   :cons-pos [0 y-cons]

   :dot-r 40
   :left-dot-pos [left-dot-x dot-y]
   :right-dot-pos [right-dot-x dot-y]

   :down-arrow-pos [left-dot-x dot-y]
   :right-arrow-pos [right-dot-x dot-y]

   :down-arrow down-arrow-params
   :right-arrow right-arrow-params})

(defn lmi-logo-2d []
  (union
   (place-2d (:l-pos logo-params)
             (polygon l-points))

   (place-2d (:m-pos logo-params)
             (polygon m-points))

   (place-2d (:i-pos logo-params)
             (polygon i-points))

   (place-2d (:cons-pos logo-params)
             (cons-frame-2d))

   (place-2d (:left-dot-pos logo-params)
             (circle :r (:dot-r logo-params)))

   (place-2d (:right-dot-pos logo-params)
             (circle :r (:dot-r logo-params)))

   (place-2d (:down-arrow-pos logo-params)
             (polygon (down-arrow-2d-points (:down-arrow logo-params))))

   (place-2d (:right-arrow-pos logo-params)
             (polygon (right-arrow-2d-points (:right-arrow logo-params))))))

(defn scad-document [shape]
  (str "$fn=96;\n\n" shape "\n"))

(defn -main [& _]
  (log "exporting 2D LMI logo")
  (log "logo-w:" logo-w)
  (spit "lmi-logo-2d.scad" (scad-document (lmi-logo-2d)))
  (println "openscad lmi-logo-2d.scad"))

(-main)
