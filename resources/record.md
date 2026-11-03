# Record

Clojure type that behaves like map.
A map is "some data".
A record is "some data that represent a paricular king of thing".
Dont think recored are maps with extra features, they are tyoe that provide
map-like behavior.

Most data is represented as map. Record are used when you need  model a
specific distinct type.

Use map for data Use record when the identiy/typeof the thing matters
Records are not he new way to create maps think of them as whay to define a
concrete type that behaves somewhat like a map

A map tells you what data you have A recored additionally tells you what king of
thik that data represents and behaves like map (meand you can sill use normal map
operations)

Records are immutable 

## Behave like maps

`(def user (->User "John" 20 "john@example.com"))`

* `(:name user)`
* assoc
* disocc
* keys
* vals
* seq
* can carry additional keys using normal map operations, don't think of a record
  as strice Java style calss with fixed fileds


Operation	Map	Record	Difference?
get	Yes	Yes	No
Keyword lookup, e.g. (:name x)	Yes	Yes	No
contains?	Yes	Yes	No
keys	Yes	Yes	No
vals	Yes	Yes	No
assoc	Yes	Yes	Usually preserves the record type
dissoc	Yes	Yes	Can change the type to a map
merge	Yes	Yes	Usually preserves the first argument's type
select-keys	Yes	Yes	Returns a regular map
update	Yes	Yes	Usually preserves the record type
conj	Yes	Yes	Depends on the input and operation
map	Yes	Yes	Returns a sequence, not a map
reduce	Yes	Yes	Works normally


Note type return record type rather than map

## Identity
* =
* identical?
* type
* instance?

What is diff between same value same object same type ?

## Records with protocols

The protocols defines what something can do
The record defined what something is
Common Clojure design pattern

can implement multiple protocols

## Working with fn

A common mistake is to put to much behacior inside records
Facor separating data from behavior

How do you write fn that works with maps and records ?
How do you contorlw what tyope of value fn accepts and returns

*  Destructuring works almost identically for maps and records.
* // TODO why almos identicall
* Ordinary function parameters do not require a record type.
* You can explicitly check whether an argument is a record,
  but most Clojure functions don't need to.
* If a function must return a record, you explicitly construct or preserve that record.
* Clojure does not automatically enforce record types in ordinary
  function arguments or return values.

You don't need to know whether every value is a map or record in  your application.
You need to know where the distinction matters.
If a function only uses keyword lookup, keeping it generic is often
the simplest solution.
If a function relies on type-specific behavior, make that requirement explicit.

TODO Validated construction

## Record vs Map
* Does the type matter ?
* Does it implement protocol ?
* Does it need type-based dispatch ?
* Is domain-data or application data ?
* Will external data need to be converted to this type ?
* Does the extra abstracton make the code easier to understand ?

## Real world examples

Stuart Sierra Component
* uses record as primary mechanism for defining components

Pedestal
* web server as record
* Pdestal component integarion
* components filed represent injected dependencies connecto represent runtime state

Lacinia
* recored used to represent GraphQL types

Transit
* records as application specific semantic types

test.check
* records as custom generated data

clojure.data.xml
* recored for domain specific XML elements

Areo
* records for app components

Real app: stream processing component
* Component + defrecord for stream processing services

The pattern
* stateful service + lifecycle + depenendice
* type identificaion
* semantic type
* structured domain values
* non of them use recored ecause "recored are better maps"