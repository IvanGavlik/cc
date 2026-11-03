(ns records)

(defrecord User [name age email])

(def user
  (->User "John" 30 "test@test.com"))

(map->Unser {:NAME "JOHN"
            :AGE 30
            :EMAIL "TEST@TEST2.COM"
            })

; Task 4 — Payment domain
; Create three records:
; CreditCard
; BankTransfer
; PayPal

; Give each appropriate fields.
; For example, don't blindly give every payment method the same fields.

; Taks 5
; Using your payment records from Task 4:
; Create:
; Payment

; with:
; pay
; Using your payment records from Task 4:
; Create:
; Payment

; with:
; pay
; cancel

; Each payment type should implement the protocol differently.
; For example, you might have:
; CreditCard → "Charging credit card"
; PayPal → "Charging PayPal"
; BankTransfer → "Creating bank transfer"; cancel

; Each payment type should implement the protocol differently.
; For example, you might have:
; CreditCard → "Charging credit card"
; PayPal → "Charging PayPal"
; BankTransfer → "Creating bank transfer"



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
 


