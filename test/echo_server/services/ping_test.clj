(ns echo-server.services.ping-test
  (:require [clojure.test :refer :all]
            [io.pedestal.http :as http]
            [echo-server.server :as server]
            [clj-http.client :as client]))

(def test-port 8080)
(def base-url (str "http://localhost:" test-port))

(defonce test-server (atom nil))

(defn start-server []
  (reset! test-server (server/run-dev)))

(defn stop-server []
  (http/stop @test-server))

(defn server-fixture [f]
  (start-server)
  (try
    (f)
    (finally
      (stop-server))))

(use-fixtures :once server-fixture)

(deftest ping-test
  (testing "ping endpoint returns 200 and 'pong\\n'"
    (let [response (client/get (str base-url "/ping"))]
      (is (= 200 (:status response)))
      (is (= "pong\n" (:body response))))))
