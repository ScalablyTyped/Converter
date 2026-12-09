package typings.properties

import org.scalablytyped.runtime.StObject
import scala.scalajs.js
import scala.scalajs.js.annotation.{JSGlobalScope, JSGlobal, JSImport, JSName, JSBracketAccess}

object mod {
  
  @JSImport("properties", "Test")
  @js.native
  open class Test () extends StObject {
    
    var _prop: Double = js.native
    
    def prop: Double = js.native
    def prop_=(v: Double): Unit = js.native
  }
  
  trait Meta extends StObject {
    
    @JSName("$1")
    var `$1`: String
    
    @JSName("$filler")
    var `$filler`: js.UndefOr[String] = js.undefined
  }
  object Meta {
    
    inline def apply(`$1`: String): Meta = {
      val __obj = js.Dynamic.literal(`$1` = `$1`.asInstanceOf[js.Any])
      __obj.asInstanceOf[Meta]
    }
    
    @scala.inline
    implicit open class MutableBuilder[Self <: Meta] (val x: Self) extends AnyVal {
      
      inline def `set$1`(value: String): Self = StObject.set(x, "$1", value.asInstanceOf[js.Any])
      
      inline def `set$filler`(value: String): Self = StObject.set(x, "$filler", value.asInstanceOf[js.Any])
      
      inline def `set$fillerUndefined`: Self = StObject.set(x, "$filler", js.undefined)
    }
  }
}
