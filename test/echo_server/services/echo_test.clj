(ns echo-server.services.echo-test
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

(deftest echo-with-message-test
  (testing "echo endpoint with message returns 200 and the message"
    (let [response (client/get (str base-url "/echo") {:query-params {:message "hello"}})]
      (is (= 200 (:status response)))
      (is (= "hello\n" (:body response))))))

(deftest echo-without-message-test
  (testing "echo endpoint without message returns 200 and 'Echo'"
    (let [response (client/get (str base-url "/echo"))]
      (is (= 200 (:status response)))
      (is (= "Echo\n" (:body response))))))
