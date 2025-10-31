insertion
deletion
eviction: lru and lfu

put, get, update
concurrent access
automatic evection
cahche hit and cache miss


-----------

storeing and retriving : key-value
limited memoruy--> eviction policy, lru lfu
get,wwrite

java genereiccs

thread safe --> concurrent operation

write to db: write policies--> 
1. write back: fast, if cache is lost and dont sync in db so data lose, 
2. write through: write cache-> then db--> db will will ack to cache--> so slow but consistent, proces is synchronous 
3. write around: write on db first, when request comes if have give the data if expired then go to db update it and give the data, but might get fault data, so eventual consistency.


-----we will use write through cache-----


for particular key we use same theread and make hash of key and then use the threads
-------------------------
FR
1. different write polices
2. different eviction policies
3. handel concurrent opertation safely
4. read your own writes
5. key value and key based hashing

we will ignore
1. request collapsing, hot loading, event logging, head of line blocking


[core components] --> [desing challenges] --> [desing principle] --> [implementaioin]
