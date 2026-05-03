<template>
  <div class="orders" style="background-color: #f0f0f0; padding: 20px;">
    <h2 style="color: #333;">Order Management</h2>
    
    <!-- Form to add new order -->
    <el-form ref="orderForm" :model="newOrder" label-width="100px">
      <el-form-item label="Product Name">
        <el-input v-model="newOrder.productName"></el-input>
      </el-form-item>
      <el-form-item label="Quantity">
        <el-input v-model="newOrder.quantity" type="number"></el-input>
      </el-form-item>
      <el-form-item label="Factory">
        <el-select v-model="newOrder.factoryName" placeholder="Select factory">
          <el-option v-for="factory in factories" :key="factory.factoryName" :label="factory.factoryName" :value="factory.factoryName"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="addOrder">Add Order</el-button>
      </el-form-item>
    </el-form>

    <!-- Table to display existing orders -->
    <el-table :data="orders" style="width: 100%">
      <el-table-column prop="productName" label="Product Name"></el-table-column>
      <el-table-column prop="quantity" label="Quantity"></el-table-column>
      <el-table-column prop="factoryName" label="Factory"></el-table-column>
      <el-table-column label="Actions">
        <template #default="scope">
          <el-button type="danger" @click="deleteOrder(scope.row.id)">Delete</el-button>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script>
import axios from 'axios';

export default {
  data() {
    return {
      orders: [],
      newOrder: {
        productName: '',
        quantity: 0,
        factoryName: null // 使用 factoryName 替代 factoryId
      },
      factories: [] // Fetch and populate factories list
    };
  },
  created() {
    this.fetchOrders();
    this.fetchFactories();
  },
  methods: {
    fetchOrders() {
      axios.get('http://localhost:8080/orders')
        .then(response => {
          this.orders = response.data;
          console.log('Fetched orders:', this.orders); // 调试输出
        })
        .catch(error => {
          console.error('Error fetching orders:', error);
        });
    },
    fetchFactories() {
      axios.get('http://localhost:8080/factories')
        .then(response => {
          this.factories = response.data;
          console.log('Fetched factories:', this.factories); // 调试输出
        })
        .catch(error => {
          console.error('Error fetching factories:', error);
        });
    },
    addOrder() {
      axios.post('http://localhost:8080/orders', {
        productName: this.newOrder.productName,
        quantity: this.newOrder.quantity,
        factoryName: this.newOrder.factoryName  // 确保正确设置 factoryName
      })
      .then(() => {
        this.fetchOrders(); // 刷新订单列表
        this.$message.success('Order added successfully');
        this.$refs.orderForm.resetFields(); // 重置表单字段
      })
      .catch(error => {
        console.error('Error adding order:', error);
        this.$message.error('Failed to add order');
      });
    },
    deleteOrder(orderId) {
      axios.delete(`http://localhost:8080/orders/${orderId}`)
        .then(() => {
          this.fetchOrders(); // 删除后刷新订单列表
          this.$message.success('Order deleted successfully');
        })
        .catch(error => {
          console.error('Error deleting order:', error);
          this.$message.error('Failed to delete order');
        });
    }
  }
};
</script>

<style scoped>
.orders {
  padding: 20px;
  background-color: #f0f0f0; /* 背景颜色 */
  color: #333; /* 文字颜色 */
}
</style>
