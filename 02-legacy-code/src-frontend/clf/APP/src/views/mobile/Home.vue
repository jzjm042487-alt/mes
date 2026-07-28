<template>
  <div class="body-bg fx-col">
    <!-- 头部 -->
    <nav class="header-search">
      <div class="fx-c-c" style="padding-left: 20px;">
        <h5>移动端模板示例</h5>
      </div>
    </nav>
    <!-- 主体列表 -->
    <main class="fx-fill " style="overflow: hidden;">
      <div class="fill-tabs">
        <div class="el-tab-pane fx-col no-search">

          <el-menu class="el-menu-vertical-demo" :router="true">

            <el-menu-item-group title="页面">
              <el-menu-item index="/tab" class="top-bor">
                <span>tab页</span>
                <el-icon style="margin-left: auto;">
                  <ArrowRight />
                </el-icon>
              </el-menu-item>
            </el-menu-item-group>

            <el-menu-item-group title="功能">
              <el-menu-item index="/qrcode" class="top-bor">
                <span>扫码</span>
                <el-icon style="margin-left: auto;">
                  <ArrowRight />
                </el-icon>
              </el-menu-item>
              <el-menu-item index="/user">
                <span>IGIX人员选择器</span>
                <el-icon style="margin-left: auto;">
                  <ArrowRight />
                </el-icon>
              </el-menu-item>
            </el-menu-item-group>

            <el-menu-item-group title="其他">
              <el-menu-item index="/readme" class="top-bor">
                <span>特别说明</span>
                <el-icon style="margin-left: auto;">
                  <ArrowRight />
                </el-icon>
              </el-menu-item>
            </el-menu-item-group>

          </el-menu>


        </div>
      </div>

    </main>
  </div>
</template>


<style scoped>.el-menu-item {
  border-bottom: 1px solid #e4e7ed;
  background-color: #fafafa;
}
.header-search{ 
  padding-bottom: 10px;
}
.top-bor {
  border-top: 1px solid #e4e7ed;
}</style>