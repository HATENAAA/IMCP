<template>
  <div class="home">
    <div class="info-section">
      <h1>智能制造云平台</h1>
      <p>
        以“工业 4.0”和“互联网+”理念为框架，智能数控设备为基础，高端工业服务为途径，整合广泛社会资源，接入数控产业领域的优势企业，
        将数控设备生产商及用户纳入网络化协同制造的生态圈，打造面向制造业全产业链开放的工业互联网平台，
        形成企业间的设计、供应、制造和服务等机加工生产全环节并行组织和协同能力，
        打造社会化协同的云制造服务平台，为企业和个人客户群体提供一站式的云制造服务。
      </p>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Home'
}
</script>

<style scoped>
.home {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 80vh;
  background-color: #f9f9f9;
  padding: 20px;
}

.info-section {
  max-width: 800px;
  background: white;
  padding: 40px;
  border-radius: 10px;
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
  text-align: center;
}

.info-section h1 {
  font-size: 2.5em;
  margin-bottom: 20px;
  color: #409eff;
}

.info-section p {
  font-size: 1.2em;
  line-height: 1.6;
  color: #666;
}
</style>