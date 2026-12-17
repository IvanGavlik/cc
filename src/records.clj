(ns records)

(defrecord User [name age email])

(def user
  (->User "John" 30 "test@test.com"))

(map->User {:NAME "JOHN"
            :AGE 30
            :EMAIL "TEST@TEST2.COM"
            })


                                        ; C-c C-k  load (compile) the whole buffer
                                        ; C-x C-e  eval
                                        ; C-c C-p  pretty-print the last result
                                        ; C-c C-z  swith between the code and REPL
                                        ; C-c M-n n set the REPL ns to the current buffer ns 
                                        ; M-p/n  REPL previous next entry


                                        ; M-. find defintion (go back M-,)
                                        ; C-c C-d d Show the docs
                                        ; C-c C-. find a namespace
                                        ; C-c C-d c ClojureDocs examples



                                        ; Task 4 — Payment domain
                                        ; Create three records:
                                        ; CreditCard
                                        ; BankTransfer
                                        ; PayPal


(defrecord CreditCard [cardholder pan expiration-date])
(defrecord BankTranser [account currency])
(defrecord PayPal [name email pan])


                                        ; Taks 5
                                        ; Using your payment records from Task 4:
                                        ; Create:
                                        ; Payment
                                        ; with:
                                        ; pay
                                        ; Each payment type should implement the protocol differently.
                                        ; For example, you might have:
                                        ; CreditCard → "Charging credit card"
                                        ; PayPal → "Charging PayPal"
                                        ; BankTransfer → "Creating bank transfer"; cancel

(defprotocol Payment
  "doc string"
  (pay [this a b] "bar docs"))

(extend-type CreditCard
  Payment
  (pay [this a b] (prn "Credit card pay " a b)))

(extend-type BankTranser
  Payment
  (pay [this a b] (prn "Bank transfer pay " a b)))

(extend-type PayPal
  Payment
  (pay [this a b] (prn "Pay pal pay" a b)))

(comment
  
  (let [bt (->BankTranser "123456" "EUR")]
    (pay bt 1 2))

  (let [bt (->PayPal "my name" "my email" "my pan")]
    (pay bt 1 2))
  
  )


                                        ; task 6
                                        ; Build a small order-processing system.
                                        ; Create:
                                        ; Order
                                        ; CreditCard
                                        ; PayPal
                                        ; BankTransfer

                                        ; Create a protocol for payment processing.
                                        ; Then create a multimethod for determining a processing fee.
                                        ; The fee should depend on:
                                        ; payment method
                                        ; and:
                                        ; order amount


(defrecord Order [item payment-record delivery-info])

(defprotocol PaymentProcess
  "doc string"
  (payment [this amount] "bar docs"))

(defmulti fee-v3 (fn [shape]
                   (class (:shape shape))))

(defmethod fee-v3 CreditCard [data]
  (* 2 (:amount data)))

(defmethod fee-v3 PayPal [data]
  (prn "fee for paypal")
  (+ 2 (:amount data)))


(extend-type Order
  PaymentProcess
  (payment [this amount]
    (prn "start payment first calculate fee")
    (pay (:payment-record this)
         amount
         (fee-v3 {:shape (:payment-record this)
                  :amount amount}
                 ))
    (prn "payment done")
    ))


(comment
  (let [playment-record (->CreditCard "test" "test" "test")
        order (->Order "item" playment-record "to-test")]
    (payment order 10))
  )


(
                                        ; better solution

 (defrecord BankTransfer [account currency])

 (defprotocol Payable
   (charge! [this amount fee]))

 (defmulti fee (fn [method _amount] (class method)))
 (defmethod fee CreditCard   [_ amount] (+ 0.30 (* 0.029 amount)))
 (defmethod fee PayPal       [_ amount] (+ 0.49 (* 0.034 amount)))
 (defmethod fee BankTransfer [_ amount] (min 5.0 (* 0.01 amount)))
 (defmethod fee :default     [m _] (throw (ex-info "No fee rule" {:method (class
                                                                           m)})))

 (defn process-order! [{:keys [payment-record] :as order} amount]
   (let [f (fee payment-record amount)]
     (charge! payment-record amount f)
     {:order order :amount amount :fee f :total (+ amount f) :status :paid}))
 )



                                        ; Task 7 — Refactor map → record
                                        ; Start with a system where users are represented as maps:
                                        ; {:id 1
                                        ;  :name "Alice"
                                        ;  :status :active}

                                        ; Create several user-related functions.
                                        ; For example:
                                        ; activate-user
                                        ; deactivate-user
                                        ; rename-user

                                        ; Then introduce: User as a record.




                                        ; task 15 for given
                                        ; http request {:method :post :path "/..." :handlers {}}
                                        ; database row {:id :name :email}
                                        ; paymet provider: Stripe paypal adyen
                                        ; app configuration: {:db-url :port}
                                        ; background job: email job, report job clueanup job
                                        ; for each one decide: map, recored protocol, multimehod, combination...

                                        ; task 16 nofitication system
                                        ; email, sms, push webhook
                                        ; support send, cancel retry
                                        ; retry strategy email -> exponentail backoff SMS -> fixed delay
                                        ; Webhook -> custom retry poliy

                                        ; taks 17 plugin sysem
                                        ; plugin lifecylce: init start stop
                                        ; app input [plugin, plugin, plugin]

                                        ; task 18 depedency injection
                                        ; storage system
                                        ; application
                                        ; -> user service
                                        ;    -> storage
                                        ; -> order serice
                                        ;    -> storage
                                        ; services shoul dnot create oen dependeny internally 



