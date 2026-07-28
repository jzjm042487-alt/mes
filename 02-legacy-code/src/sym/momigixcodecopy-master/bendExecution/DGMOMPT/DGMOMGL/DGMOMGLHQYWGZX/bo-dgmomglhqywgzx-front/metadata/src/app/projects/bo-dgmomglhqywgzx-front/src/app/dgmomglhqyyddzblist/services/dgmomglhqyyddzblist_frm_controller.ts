import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { ResponseInfo, BefRepository } from '@farris/bef';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
@Injectable()
export class DGMOMGLHQYYDDZBListFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }

  /**
   * 正则校验录入的部分
   * @remarks 
   * @returns 
   */
  validateString(str): any {
    const regex = /^\d+(?:\.\d*)?(?:\/\d+(?:\.\d*)?)*$/;
    return regex.test(str)
  }
  /**
    * 计算平均值
    * @remarks 
    * @returns 
    */
  calculateAverageFromString(inputString): any {
    // 使用正则表达式匹配所有数字部分，包括整数和小数
    const numbers = inputString.match(/\d+(?:\.\d+)?/g);

    // 如果没有匹配到任何数字，返回 null 或抛出一个错误
    if (!numbers) {
      return this.messageService.error("请检查实测值格式，按照'N1'或'N1/N2'隔开！")
    }

    // 将匹配到的字符串数组转换为数字数组，并计算总和
    const sum = numbers.map(Number).reduce((accumulator, currentValue) => accumulator + currentValue, 0);

    // 计算平均值
    const average =Math.round(sum / numbers.length) ;

    // 返回平均值
    return average;
  }


  /**
   * 母材实测值HB绑定字段值变化后事件
   * @remarks 
   * @returns 
   */
  momMcscz1FieldValueChanged(hb, hbhcd): any {
    console.log("hb, hbhcd", hb, hbhcd)
    let numberaveragehb;
    let numberhbhcdhb;
    let czvalue
    if ((hb && !this.validateString(hb)) || (hbhcd && !this.validateString(hbhcd))) {
      return this.messageService.error("请检查实测值格式，按照'N1'或'N1/N2'隔开！")
    } else {

      //根据hb, hbhcd是否有值，给对应的平均值赋值
      if (hb) {
        //提取‘167/168/452.23’的数字部分取平均值
        numberaveragehb = this.calculateAverageFromString(hb);
        // console.log("numberaveragehb", numberaveragehb)
        //赋值给当前行
        this.frameContext.appContext.frameContextManager.getFrameContextById("root-component").bindingData.setValue(['momMcpjz1'], numberaveragehb, true, true);
        // this.frameContext.bindingData.setValue(['dgmomljcrkmxsyms','momGoodsAllocation', 'momGoodsAllocation_MomGoodsAllocation'], "", true, true);
        // this.bindingData,setValue(['子表s', "关联字段本身", "关联字段本身_关联带出字段"], deliveryDate, true, true)
        // deliveryDate:赋值字段
        // true:是否同步
        // true:到变更集
      }
      if (hbhcd) {
        //提取‘167/168/452.23’的数字部分取平均值
        numberhbhcdhb = this.calculateAverageFromString(hbhcd);
        // console.log("numberhbhcdhb", numberhbhcdhb)
        //赋值给当前行
        this.frameContext.appContext.frameContextManager.getFrameContextById("root-component").bindingData.setValue(['momMcpjz2'], numberhbhcdhb, true, true);

      }
    }

    //如果两个平均值都存在就hb-hbhcd的差值赋值
    if (numberaveragehb && numberhbhcdhb) {
      czvalue = numberaveragehb - numberhbhcdhb
      this.frameContext.appContext.frameContextManager.getFrameContextById("root-component").bindingData.setValue(['momCorrectedValue'], czvalue, true, true);
    }
    //获取母材的实测值hb,母材的实测值hbhcd 按照/进行录入，如果有一个不是/隔开就提示报错写一个正则方法调用保存的时候需要遍历每一行

  }

  /**
   * 母材平均值HB绑定字段值变化后事件
   * @remarks 
   * @returns 
   */
  momMcpjz1FieldValueChanged(pjz1, pjz2): any {
    console.log("pjz1,pjz2", pjz1, pjz2)
  }
}
