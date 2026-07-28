import { Injectable } from '@angular/core';
import { CommandService, FormMessageService } from '@farris/command-services';
import { FrameContext } from '@farris/devkit';

@Injectable()
export class WeldDiagramParamWHFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private commandService: CommandService,
    private mesg: FormMessageService
  ) { }
  /**
   *自定义新增
   * @remarks 
   * @returns 
   */
  myadd() {
    //调用自带的新增
    this.commandService.execute("LoadAndAdd1").subscribe(() => {
      //新增状态默认val为false;
      document.querySelectorAll(".nullvalue").forEach(item => {
        item.setAttribute("style", "opacity:0")
      })
      //调用赋值null事件
      this.toolBarItemClick();
    });
  }
  /**
   *自定义编辑
   * @remarks 
   * @returns 
   */
  myedit() {
    //val不为true就统统为false不显示
    const val = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid']).selections[0].data.momISendVal;
    //console.log(42, val)
    this.commandService.execute("LoadAndEdit1").subscribe(() => {
      if (val == false) {
        document.querySelectorAll(".nullvalue").forEach(item => {
          item.setAttribute("style", "opacity:0")
        })
      } else if (val == true) {
        document.querySelectorAll(".nullvalue").forEach(item => {
          item.setAttribute("style", "opacity:1")
        })
        // debugger
        this.momSelDrawLookupPicked1();
      }
      //调用赋值null事件
      this.toolBarItemClick();
    });

  }
  /**
     *自定义查看
     * @remarks 
     * @returns 
     */
  myview() {
    //val不为true就统统为false不显示
    const val = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid']).selections[0].data.momISendVal;
    //console.log(42, val)

    //调用自带的查看
    this.commandService.execute("LoadAndView1").subscribe(() => {
      if (val == false) {
        document.querySelectorAll(".nullvalue").forEach(item => {
          item.setAttribute("style", "opacity:0")
        })
      } else if (val == true) {
        document.querySelectorAll(".nullvalue").forEach(item => {
          item.setAttribute("style", "opacity:1")
        })
                this.momSelDrawLookupPicked1();

      }
      //调用赋值null事件
      this.toolBarItemClick();
    })
  }

  /**
   * 赋值null勿删点击事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick(): any {
    //console.log('赋值null勿删点击事件')
    //momPipelength
    if (this.frameContext.bindingData['momPipelength'] == 0 || this.frameContext.bindingData['momPipelength'] == null) {
      this.frameContext.bindingData.setValue(['momPipelength'], null, true, true);
      document.querySelectorAll(".weld").forEach(item => { item.setAttribute("style", "opacity:0") });//焊接
      document.querySelectorAll(".flatsteel").forEach(item => { item.setAttribute("style", "opacity:0") });//编钢
    }
    if (this.frameContext.bindingData['momPitch'] > 0) { return } {
      this.frameContext.bindingData.setValue(['momPitch'], null, true, true);
    }
    if (this.frameContext.bindingData['momSlope'] > 0) { return } {
      this.frameContext.bindingData.setValue(['momSlope'], null, true, true);
    }
    if (this.frameContext.bindingData['momWeldPos1'] > 0) { return } {
      this.frameContext.bindingData.setValue(['momWeldPos1'], null, true, true);
    }
    if (this.frameContext.bindingData['momWeldPos2'] > 0) { return } {
      this.frameContext.bindingData.setValue(['momWeldPos2'], null, true, true);
    }
    if (this.frameContext.bindingData['momFlatSteelPost1'] > 0) { return } {
      this.frameContext.bindingData.setValue(['momFlatSteelPost1'], null, true, true);
    }
    if (this.frameContext.bindingData['momFlatSteelPost2'] > 0) { return } {
      this.frameContext.bindingData.setValue(['momFlatSteelPost2'], null, true, true);
    }
  }

  /**
   * 管子长度绑定字段值变化后事件
   * @remarks 
   * @returns 
   */
  momPipelengthFieldValueChanged(): any {
    //判断这个字段值>0就正常显示
    //momPipelength
    if (this.frameContext.bindingData['momPipelength'] == 0 || this.frameContext.bindingData['momPipelength'] == null) {
      this.frameContext.bindingData.setValue(['momPipelength'], null, true, true);
      document.querySelectorAll(".weld").forEach(item => { item.setAttribute("style", "opacity:0") });//焊接
      document.querySelectorAll(".flatsteel").forEach(item => { item.setAttribute("style", "opacity:0") });//编钢
    }
    if (this.frameContext.bindingData['momPipelength'] > 0) {
      this.frameContext.bindingData.setValue(['momPipelength'], this.frameContext.bindingData['momPipelength'], true, true);
      document.querySelectorAll(".weld").forEach(item => { item.setAttribute("style", "opacity:1") });//焊接
      document.querySelectorAll(".flatsteel").forEach(item => { item.setAttribute("style", "opacity:1") });//编钢
    }
  }

  /**
   * 节距绑定字段值变化后事件
   * @remarks 
   * @returns 
   */
  momPitchFieldValueChanged(): any {
    //判断这个字段值>0就正常显示
    //momPitch
    if (this.frameContext.bindingData['momPitch'] == 0 || this.frameContext.bindingData['momPitch'] == null) {
      this.frameContext.bindingData.setValue(['momPitch'], null, true, true);
    }
    if (this.frameContext.bindingData['momPitch'] > 0) {
      this.frameContext.bindingData.setValue(['momPitch'], this.frameContext.bindingData['momPitch'], true, true);
    }
  }

  /**
   * 扁钢位置1绑定字段值变化后事件
   * @remarks 
   * @returns 
   */
  momFlatSteelPost1FieldValueChanged(): any {
    //判断这个字段值>0就正常显示
    //momFlatSteelPost1
    if (this.frameContext.bindingData['momFlatSteelPost1'] == 0 || this.frameContext.bindingData['momFlatSteelPost1'] == null) {
      this.frameContext.bindingData.setValue(['momFlatSteelPost1'], null, true, true);
      document.querySelectorAll(".momFlatSteelPost1").forEach(item => { item.setAttribute("style", "opacity:0") });//扁钢1 
    }
    if (this.frameContext.bindingData['momFlatSteelPost1'] > 0) {
      this.frameContext.bindingData.setValue(['momFlatSteelPost1'], this.frameContext.bindingData['momFlatSteelPost1'], true, true);
      document.querySelectorAll(".momFlatSteelPost1").forEach(item => { item.setAttribute("style", "opacity:1") });//扁钢1
    }
  }

  /**
   * 扁钢位置2绑定字段值变化后事件
   * @remarks 
   * @returns 
   */
  momFlatSteelPost2FieldValueChanged(): any {
    //判断这个字段值>0就正常显示
    //momFlatSteelPost2
    if (this.frameContext.bindingData['momFlatSteelPost2'] == 0 || this.frameContext.bindingData['momFlatSteelPost2'] == null) {
      this.frameContext.bindingData.setValue(['momFlatSteelPost2'], null, true, true);
      document.querySelectorAll(".momFlatSteelPost2").forEach(item => { item.setAttribute("style", "opacity:0") });//扁钢2
    }
    if (this.frameContext.bindingData['momFlatSteelPost2'] > 0) {
      this.frameContext.bindingData.setValue(['momFlatSteelPost2'], this.frameContext.bindingData['momFlatSteelPost2'], true, true);
      document.querySelectorAll(".momFlatSteelPost2").forEach(item => { item.setAttribute("style", "opacity:1") });//扁钢2
    }
  }

  /**
   * 焊接位置1绑定字段值变化后事件
   * @remarks 
   * @returns 
   */
  momWeldPos1FieldValueChanged(): any {
    //判断这个字段值>0就正常显示
    //momWeldPos1
    if (this.frameContext.bindingData['momWeldPos1'] == 0 || this.frameContext.bindingData['momWeldPos1'] == null) {
      this.frameContext.bindingData.setValue(['momWeldPos1'], null, true, true);
      document.querySelectorAll(".momWeldPos1").forEach(item => { item.setAttribute("style", "opacity:0") });//焊接位置1 
    }
    if (this.frameContext.bindingData['momWeldPos1'] > 0) {
      this.frameContext.bindingData.setValue(['momWeldPos1'], this.frameContext.bindingData['momWeldPos1'], true, true);
      document.querySelectorAll(".momWeldPos1").forEach(item => { item.setAttribute("style", "opacity:1") });//焊接位置1
    }
  }

  /**
   * 焊接位置2绑定字段值变化后事件
   * @remarks 
   * @returns 
   */
  momWeldPos2FieldValueChanged(): any {
    //判断这个字段值>0就正常显示
    //momWeldPos2
    if (this.frameContext.bindingData['momWeldPos2'] == 0 || this.frameContext.bindingData['momWeldPos2'] == null) {
      this.frameContext.bindingData.setValue(['momWeldPos2'], null, true, true);
      document.querySelectorAll(".momWeldPos2").forEach(item => { item.setAttribute("style", "opacity:0") });// 焊接位置2
    }
    if (this.frameContext.bindingData['momWeldPos2'] > 0) {
      this.frameContext.bindingData.setValue(['momWeldPos2'], this.frameContext.bindingData['momWeldPos2'], true, true);
      document.querySelectorAll(".momWeldPos2").forEach(item => { item.setAttribute("style", "opacity:1") });//焊接位置2
    }
  }

  /**
   * 选择简图帮助后事件
   * @remarks 
   * @returns 
   */
  momSelDrawLookupPicked(): any {
    //选择了简图名称，获取帮助里图片信息，切换html的背景图
    const imgid = this['context'].eventParam.diagramFileUP.attachmentId;
    this.frameContext.bindingData.setValue(["momBgImage"], imgid, true, true);
  }
    /**
   * 选择简图帮助后视图初始化事件
   * @remarks 
   * @returns 
   */
  momSelDrawLookupPicked1(): any {
    // debugger
    //选择了简图名称，获取帮助里图片信息，切换html的背景图
    var uistate = this.frameContext.appContext.frameContextManager.getFrameContextById("WeldDiagramParamWH-ugwu-component_welddiagramparamwh_root-component").uiState;
    const imgid = uistate['imgid'];
    this.frameContext.bindingData.setValue(["momBgImage"], imgid, true, true);
  }

  /**
   * 是否传值绑定字段值变化后事件
   * @remarks 
   * @returns 
   */
  momISendValFieldValueChange(val): any {
    //console.log(val)
    if (val == false) {
      //就不传参 这里是将值藏起来
      document.querySelectorAll(".nullvalue").forEach(item => {
        item.setAttribute("style", "opacity:0")
      })

    } else if (val == true) {
      //传参
      document.querySelectorAll(".nullvalue").forEach(item => {
        item.setAttribute("style", "opacity:1")
      })
    }

  }
}
