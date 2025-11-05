(ns echo-server.services.echo
  (:import (java.time LocalDate)
           (java.time.format DateTimeFormatter)))

(defn handler [request]
  (let [message (get-in request [:params :message] "Echo")
        current-date (LocalDate/now)
        formatter (DateTimeFormatter/ofPattern "yyyy-MM-dd")
        formatted-date (.format current-date formatter)]
    {:status 200 :body (str message "_" formatted-date "\n")}))
