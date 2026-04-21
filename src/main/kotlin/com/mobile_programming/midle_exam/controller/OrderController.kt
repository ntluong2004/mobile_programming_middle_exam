package com.mobile_programming.midle_exam.controller

import com.mobile_programming.midle_exam.entity.OrderEntity
import com.mobile_programming.midle_exam.service.IOrderService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@CrossOrigin(origins = ["*"])
@RestController
@RequestMapping("/orders")
class OrderController {
    @Autowired
    private val orderService: IOrderService? = null

    @get:GetMapping
    val allOrders: ResponseEntity<MutableList<OrderEntity?>?>
        get() {
            println("getAllOrders")
            return ResponseEntity.ok<MutableList<OrderEntity?>?>(
                orderService!!.findAll()
            )
        }

    @GetMapping("/{id}")
    fun getOrderById(@PathVariable id: Int?): ResponseEntity<OrderEntity?> {
        return ResponseEntity.ok<OrderEntity?>(orderService!!.findById(id))
    }

    @PostMapping
    fun createOrder(@RequestBody orderEntity: OrderEntity?): ResponseEntity<OrderEntity?> {
        return ResponseEntity<OrderEntity?>(orderService!!.save(orderEntity), HttpStatus.CREATED)
    }

    @PutMapping("/{id}")
    fun updateOrder(@PathVariable id: Int?, @RequestBody orderEntity: OrderEntity?): ResponseEntity<OrderEntity?> {
        return ResponseEntity.ok<OrderEntity?>(orderService!!.update(id, orderEntity))
    }

    @DeleteMapping("/{id}")
    fun deleteOrder(@PathVariable id: Int?): ResponseEntity<Void?> {
        orderService!!.delete(id)
        return ResponseEntity.noContent().build<Void?>()
    }

    @GetMapping("/search")
    fun searchOrders(@RequestParam name: String): ResponseEntity<List<OrderEntity>> {
        val results = orderService!!.searchByName(name)
        return ResponseEntity.ok(results)
    }
}