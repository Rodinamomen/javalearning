package stack

class  Stack <T> (){
    private var entries : Array<Any?> = arrayOfNulls(0)
    private var top: Int  = -1
    private var size : Int = 0
    fun isEmpty (): Boolean = size == 0
    fun push(item : T) {
        top += 1
        entries[top] = item
    }
    fun pop() {
        if(!isEmpty())
        entries[top] = null
    }
    fun peek() : T? {
        return entries[top] as T?
    }
}