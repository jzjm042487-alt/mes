
<template>
  <div>
    <button @click="sendMsg()">发送</button>
    <el-input v-model="res" style="width:100px"  placeholder="请输入内容"></el-input> <button @click="serial()">开启扫码</button>
  </div>
</template>
<script>
export default {
  data() {
    return {
      writer : null,
      getData : [],
      timeOut: '',
      res: '',
  }
},
  created() {

  },
  methods: {
    toUint8Arr(str) {
      const buffer = [];
      for (let i of str) {
        const _code = i.charCodeAt(0);
        if (_code < 0x80) {
          buffer.push(_code);
        } else if (_code < 0x800) {
          buffer.push(0xc0 + (_code >> 6));
          buffer.push(0x80 + (_code & 0x3f));
        } else if (_code < 0x10000) {
          buffer.push(0xe0 + (_code >> 12));
          buffer.push(0x80 + (_code >> 6 & 0x3f));
          buffer.push(0x80 + (_code & 0x3f));
        }
      }
      return Uint8Array.from(buffer);
    },
    //uint8array转String
    Uint8ArrayToString(serialData) {
      var out, i, len, c;
      var char2, char3;
      out = "";
      len = serialData.length;
      i = 0;
      while (i < len) {
        c = serialData[i++];
        switch (c >> 4) {
          case 0: case 1: case 2: case 3: case 4: case 5: case 6: case 7:
            // 0xxxxxxx
            out += String.fromCharCode(c);
            break;
          case 12: case 13:
            // 110x xxxx   10xx xxxx
            char2 = serialData[i++];
            out += String.fromCharCode(((c & 0x1F) << 6) | (char2 & 0x3F));
            break;
          case 14:
            // 1110 xxxx  10xx xxxx  10xx xxxx
            char2 = serialData[i++];
            char3 = serialData[i++];
            out += String.fromCharCode(((c & 0x0F) << 12) |
              ((char2 & 0x3F) << 6) |
              ((char3 & 0x3F) << 0));
            break;
        }
      }
      return out;
    },

    async sendMsg() {
      //信息 49, 50, 51, 13---123  116,101, 115, 116, 13---test
      const data = new Uint8Array(this.toUint8Arr('test1234'))
      await this.writer.write(data);
    },
    async serial() {
      // 浏览器支持serial
      if ('serial' in navigator) {
        console.log('当前浏览器支持serial')
        // 提示用户选择一个串口
        const port = await navigator.serial.requestPort();
        // 获取用户之前授予网站访问权限的所有串口.
        const ports = await navigator.serial.getPorts();
        //打开串口
        baudRate: 9600//波特率
        dataBits: 8//数据位（7 或 8）
        stopBits: 1//停止位（1 或 2）
        parity: '?'//校验位"none"、"偶even"、"奇odd"
        bufferSize: 512//读写缓冲区大小（必须小于 16MB）
        flowControl: "none"//流量控制模式。"none"、"hardware"
        await port.open({ baudRate: 9600 })
        const reader = port.readable.getReader();
        this.writer = port.writable.getWriter();
        try {
          while (true) {
            const { value, done } = await reader.read();
            if (done) {
              reader.releaseLock();
              break;
            }
            let arr = Array.from(value);
            this.getData.push(...arr);
            if (this.timeOut) clearTimeout(this.timeOut);  //不知道为什么返回数据会分批，所以做了防抖
            this.timeOut = setTimeout(() => {
              this.res = this.Uint8ArrayToString(new Uint8Array(this.getData))
              console.log(this.getData, 'Uint8ArrayToString');
              this.getData = [];
              this.timeOut = null;
            }, 200)
          }
        } catch (error) {
          console.error(error)
        } finally {
          reader.releaseLock();
          console.log('允许稍后关闭串口。');
          await port.close();
        }
      } else {
        console.log('不支持');
      }
    }
  }
}

</script>

   
   