
import { Pipe, PipeTransform, Injectable } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { TranslateHttpLoader } from '@ngx-translate/http-loader';
import { Resolve, ActivatedRouteSnapshot, RouterStateSnapshot } from '@angular/router';
import { Observable, of } from 'rxjs';
import { catchError, switchMap } from "rxjs/operators";
import { HttpClient } from '@angular/common/http';
import { DomSanitizer} from '@angular/platform-browser';
import { BasePathService } from '@farris/rtf';
export function createTranslateLoader(http: HttpClient,version:string) {
  let versionSuffix = "";
  if (version) {
    versionSuffix = "?v=" + version;
  }
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglsymxtsjsbgl-front/dgmomglhqysbcn/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"contentcontainer_3462":"","listnav_8749":"列表导航","externalcontainer_6776":"","contentcontainer_5259":"","contentcontainer_8092":"","header_3165":"","Header/header_3165/mainTitle":"设备产能表","Header/header_3165/subTitle":"","momWorkshop_ac424cae_rzse":"所属车间","momOrgsys_MomOrgsys_name_9525f1de_pzl4":"所属车间","list-filter-container-o450":"","list-filter-o450":"","ListFilter/list-filter-o450/7a9238c9-05f2-42a1-adea-99877b541534":"设备主次","ListFilter/list-filter-o450/7a9238c9-05f2-42a1-adea-99877b541534/placeHolder":"","modalcontainer_1839":"","externalcontainer_2913":"","list-nav":"","external-tree-component":"","list-filter-container-nl1t":"","list-filter-nl1t":"","ListFilter/list-filter-nl1t/3c151454-8f36-4d58-8975-672ff0b3bee6":"设备编号","ListFilter/list-filter-nl1t/3c151454-8f36-4d58-8975-672ff0b3bee6/placeHolder":"","ListFilter/list-filter-nl1t/7a9238c9-05f2-42a1-adea-99877b541534":"设备主次","ListFilter/list-filter-nl1t/7a9238c9-05f2-42a1-adea-99877b541534/placeHolder":"","list-filter-container-6soh":"","list-filter-6soh":"","ListFilter/list-filter-6soh/7a9238c9-05f2-42a1-adea-99877b541534":"设备主次","ListFilter/list-filter-6soh/7a9238c9-05f2-42a1-adea-99877b541534/placeHolder":"","ListFilter/list-filter-6soh/0611786e-bc24-4715-bde2-000064960f36":"类型编号","ListFilter/list-filter-6soh/0611786e-bc24-4715-bde2-000064960f36/placeHolder":"","ListFilter/list-filter-6soh/ac424cae-f503-4ede-bae7-7d5c361f00f8":"所属车间","ListFilter/list-filter-6soh/ac424cae-f503-4ede-bae7-7d5c361f00f8/placeHolder":"","momWorkshop_ac424cae_g5t1":"所属车间","list-filter-container-1cw9":"","list-filter-1cw9":"","ListFilter/list-filter-1cw9/3c151454-8f36-4d58-8975-672ff0b3bee6":"设备编号","ListFilter/list-filter-1cw9/3c151454-8f36-4d58-8975-672ff0b3bee6/placeHolder":"","ListFilter/list-filter-1cw9/7a9238c9-05f2-42a1-adea-99877b541534":"设备主次","ListFilter/list-filter-1cw9/7a9238c9-05f2-42a1-adea-99877b541534/placeHolder":"","ListFilter/list-filter-1cw9/ac424cae-f503-4ede-bae7-7d5c361f00f8":"所属车间","ListFilter/list-filter-1cw9/ac424cae-f503-4ede-bae7-7d5c361f00f8/placeHolder":"","ListFilter/list-filter-1cw9/25900e21-e726-4f00-a19a-00e65eb41c82":"所属车间","ListFilter/list-filter-1cw9/25900e21-e726-4f00-a19a-00e65eb41c82/placeHolder":"","momOrgMy_MomOrgMy_name_25900e21_jfch":"所属车间","button-view":"查看","ToolBar-cloned-d4fa":"删除子表3","button-delete":"删除","ToolBar-cloned-292h":"打开弹窗","header_3826":"","Header/header_3826/mainTitle":"标题","Header/header_3826/subTitle":"","header_2362":"","Header/header_2362/mainTitle":"子表","Header/header_2362/subTitle":"","header_3801":"","Header/header_3801/mainTitle":"标题","Header/header_3801/subTitle":"","ToolBar-cloned-ai03":"删除子表","toolBarItem-373c":"按钮","header-nav":"","header_5692":"","Header/header_5692/mainTitle":"设备台账","Header/header_5692/subTitle":"","page-header-title":"","layout_7019":"","responselayout_6872":"","layout_0385":"","htmltemplate_2299":"","layout_7029":"","page-header-toolbar1":"","button-add1":"新增","button-edit1":"修改","toolBarItem-1v9d":"删除","toolBarItem-1v0d":"删除","button-add":"新增","button-edit":"修改","page-header-title3":"","header-navtop":"","header-title-containertop":"","page-header-title396":"","page-header-toolbartop":"","button-addtop":"新增","button-edittop":"修改","toolBarItem-0rl6":"新增","toolBarItem-wlqk":"按钮","toolBarItem-t6kp":"按钮","toolBarItem-alkf":"新增","toolBarItem-fvm8":"修改","toolBarItem-3e6j":"删除","toolBarItem-tcwt":"按钮","toolBarItem-sk8l":"按钮","toolBarItem-3iny":"按钮","toolBarItem-53q9":"测试按钮","toolBarItem-i7ll":"新增","toolBarItem-nrif":"修改","root-component":"","root-layout-wrapper":"","root-layout-content-wrapper":"","page-content-wrapper":"","page-content-main-wrapper":"","root-layout":"","main-container":"","content-splitter":"","content-list":"","left-data-grid-component-ref":"","content-main":"","modalcontainer_8029":"","page-header":"","header-nav1139":"","header-title-container":"","page-header-title2":"","title":"设备加工能力","page-header-toolbar":"","toolBarItem-5dpy":"新增","toolBarItem-1zbx":"修改","toolBarItem-1v8d":"删除","right-data-grid-component-ref":"","left-data-grid-component":"","left-data-grid-section":"","Section/left-data-grid-section/mainTitle":"","Section/left-data-grid-section/subTitle":"","list-filter-container-gks2":"","list-filter-gks2":"","ListFilter/list-filter-gks2/3c151454-8f36-4d58-8975-672ff0b3bee6":"设备编号","ListFilter/list-filter-gks2/3c151454-8f36-4d58-8975-672ff0b3bee6/placeHolder":"","ListFilter/list-filter-gks2/7a9238c9-05f2-42a1-adea-99877b541534":"设备主次","ListFilter/list-filter-gks2/7a9238c9-05f2-42a1-adea-99877b541534/placeHolder":"","ListFilter/list-filter-gks2/b9c2ba6f-3f40-45cc-8972-64ff1a4b5416":"所属车间","ListFilter/list-filter-gks2/b9c2ba6f-3f40-45cc-8972-64ff1a4b5416/placeHolder":"","left-data-grid":"","DataGrid/left-data-grid/lineNumberTitle":"","DataGrid/left-data-grid/OperateEditButton":"编辑","DataGrid/left-data-grid/OperateDeleteButton":"删除","DataGrid/left-data-grid/OperateColumn":"操作","momWorkshop_MomWorkshop_MomFactoryName_b9c2ba6f_jrj0":"所属车间","momproductionine_Momproductionine_MomLineName_dc80140e_xz72":"所属产线","momEquipmentNumber_3c151454_2lfl":"设备编号","momEquipmentName_4161c993_sxr9":"设备名称","momSpecificationModel_58357a19_q5zw":"规格型号","momTypeNumber_0611786e_x8ap":"类型编号","momTypeName_3759d9ae_tswt":"类型名称","momEquipmentPrimarySecondary_7a9238c9_mf6m":"设备主次","momFunctionLocation_973b16de_0cvj":"功能位置","momInstallationLocation_cba91122_zrbn":"安装地点","momDepartmentCharge_65fb3671_1k1e":"分管部门","momSupplier_e6725ebf_izs4":"供货商","right-data-grid-component":"","right-data-grid-section":"","Section/right-data-grid-section/mainTitle":"","Section/right-data-grid-section/subTitle":"","right-data-grid":"","DataGrid/right-data-grid/lineNumberTitle":"","DataGrid/right-data-grid/OperateEditButton":"编辑","DataGrid/right-data-grid/OperateDeleteButton":"删除","DataGrid/right-data-grid/OperateColumn":"操作","mominfoCode_bec39d23_sl80":"设备编号","momInfoName_90af0628_nq70":"设备名字","momInfoMaterial1_bc254657_ejcn":"材质1","momInfoMaterial12_2597057e_himm":"材质2","momWalkThickness1UP_92cb0ee9_qkz8":"壁厚上限1","momWalkThickness1_e2a59e12_jdm4":"壁厚上限2","momWalkThickness2UP_2091d0aa_qfan":"壁厚下限1","momWalkThickness2_b9208aba_3yhu":"壁厚下限2","momDiameter1UP_206642fc_eocv":"直径上限1","momDiameter1_5243bc53_y8n4":"直径上限2","momDiameter2UP_9e037ad6_qq49":"直径下限1","momDiameter2_99dc93f9_oti3":"直径下限2","momBendingRa_cf3d7dbb_qkez":"弯曲半径","momBendingAn_9511c290_jijv":"弯曲角度","momStatisticalDi_a18a1c66_fhhl":"统计维度","momTactTimeUP_ff8c60b2_irm8":"生产节拍上下限上限","momTactTime_63e8f9b8_p7vj":"生产节拍上下限下限","momWorkOrder_a6d29325_dkph":"工序","momMaximumlen1_fa1eab8b_ukj0":"长度上限1","momMaximumlen2_2ff00b13_aj8g":"长度上限2","momMinimumlen1_313f1f52_73z8":"长度下限1","momMinimumlen2_19b3f25c_e92p":"长度下限2","modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momStatisticalDi_2e38df15_rg80/placeHolder":"","modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momWorkOrder_2811bd8e_y3vh/placeHolder":"","modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momInfoMaterial1_da3aa821_4ywv/placeHolder":"","modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momInfoMaterial12_b8bed707_mh06/placeHolder":"","modalcontainer_8029_dgmomglhqysbcnxqcard_toolBarItem-yks9":"测试","modalcontainer_8029_dgmomglhqysbcnxqcard_toolBarItem-q1dv":"测试","modalcontainer_8029_dgmomglhqysbcnxqcard_momMaximumlength1_b7d37bf2_0q0q":"长度上限1","modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momMaximumlength1_b7d37bf2_0q0q/placeHolder":"","modalcontainer_8029_dgmomglhqysbcnxqcard_momMaximumlength2_8a8ec7ee_mrlf":"长度上限2","modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momMaximumlength2_8a8ec7ee_mrlf/placeHolder":"","modalcontainer_8029_dgmomglhqysbcnxqcard_momMinimumlength1_8f11d474_lh11":"长度下限1","modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momMinimumlength1_8f11d474_lh11/placeHolder":"","modalcontainer_8029_dgmomglhqysbcnxqcard_momMinimumlength2_8a9a22d1_okz4":"长度下限2","modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momMinimumlength2_8a9a22d1_okz4/placeHolder":"","modalcontainer_8029_dgmomglhqysbcnxqcard_root-component":"","modalcontainer_8029_dgmomglhqysbcnxqcard_root-layout":"","modalcontainer_8029_dgmomglhqysbcnxqcard_page-layout":"","modalcontainer_8029_dgmomglhqysbcnxqcard_page-container":"","modalcontainer_8029_dgmomglhqysbcnxqcard_page-header":"","modalcontainer_8029_dgmomglhqysbcnxqcard_header-nav":"","modalcontainer_8029_dgmomglhqysbcnxqcard_header-title-container":"","modalcontainer_8029_dgmomglhqysbcnxqcard_page-header-title":"","modalcontainer_8029_dgmomglhqysbcnxqcard_title":"设备产能详情维护","modalcontainer_8029_dgmomglhqysbcnxqcard_page-header-toolbar":"","modalcontainer_8029_dgmomglhqysbcnxqcard_button-add":"新增","modalcontainer_8029_dgmomglhqysbcnxqcard_button-edit":"编辑","modalcontainer_8029_dgmomglhqysbcnxqcard_basic-form-component-ref":"","modalcontainer_8029_dgmomglhqysbcnxqcard_footer-buttons":"","modalcontainer_8029_dgmomglhqysbcnxqcard_button-save":"保存","modalcontainer_8029_dgmomglhqysbcnxqcard_button-cancel":"取消","modalcontainer_8029_dgmomglhqysbcnxqcard_basic-form-component":"","modalcontainer_8029_dgmomglhqysbcnxqcard_basic-form-section":"","modalcontainer_8029_dgmomglhqysbcnxqcard_Section/basic-form-section/mainTitle":"填报信息","modalcontainer_8029_dgmomglhqysbcnxqcard_Section/basic-form-section/subTitle":"","modalcontainer_8029_dgmomglhqysbcnxqcard_basic-form-layout":"","modalcontainer_8029_dgmomglhqysbcnxqcard_mominfoCode_f476b6ee_9bo0":"设备编码","modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/mominfoCode_f476b6ee_9bo0/placeHolder":"","modalcontainer_8029_dgmomglhqysbcnxqcard_momStatisticalDi_2e38df15_rg80":"节拍维度","modalcontainer_8029_dgmomglhqysbcnxqcard_LookupEdit/momStatisticalDi_2e38df15_rg80/placeHolder":"","modalcontainer_8029_dgmomglhqysbcnxqcard_LookupEdit/momStatisticalDi_2e38df15_rg80/dialogTitle":"","modalcontainer_8029_dgmomglhqysbcnxqcard_momInfoName_285cd982_fv9e":"设备名字","modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momInfoName_285cd982_fv9e/placeHolder":"","modalcontainer_8029_dgmomglhqysbcnxqcard_momWorkOrder_2811bd8e_y3vh":"工序","modalcontainer_8029_dgmomglhqysbcnxqcard_LookupEdit/momWorkOrder_2811bd8e_y3vh/placeHolder":"","modalcontainer_8029_dgmomglhqysbcnxqcard_LookupEdit/momWorkOrder_2811bd8e_y3vh/dialogTitle":"","modalcontainer_8029_dgmomglhqysbcnxqcard_momInfoMaterial1_da3aa821_4ywv":"材质1","modalcontainer_8029_dgmomglhqysbcnxqcard_LookupEdit/momInfoMaterial1_da3aa821_4ywv/placeHolder":"","modalcontainer_8029_dgmomglhqysbcnxqcard_LookupEdit/momInfoMaterial1_da3aa821_4ywv/dialogTitle":"","modalcontainer_8029_dgmomglhqysbcnxqcard_momInfoMaterial12_b8bed707_mh06":"材质2","modalcontainer_8029_dgmomglhqysbcnxqcard_LookupEdit/momInfoMaterial12_b8bed707_mh06/placeHolder":"","modalcontainer_8029_dgmomglhqysbcnxqcard_LookupEdit/momInfoMaterial12_b8bed707_mh06/dialogTitle":"","modalcontainer_8029_dgmomglhqysbcnxqcard_momWalkThickness1UP_617f36c3_l2pw":"壁厚上限1","modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momWalkThickness1UP_617f36c3_l2pw/placeHolder":"","modalcontainer_8029_dgmomglhqysbcnxqcard_momWalkThickness1_e377a112_ysco":"壁厚下限1","modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momWalkThickness1_e377a112_ysco/placeHolder":"","modalcontainer_8029_dgmomglhqysbcnxqcard_momWalkThickness2UP_7caec150_pxc0":"壁厚上限2","modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momWalkThickness2UP_7caec150_pxc0/placeHolder":"","modalcontainer_8029_dgmomglhqysbcnxqcard_momWalkThickness2_fd996985_n6qa":"壁厚下限2","modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momWalkThickness2_fd996985_n6qa/placeHolder":"","modalcontainer_8029_dgmomglhqysbcnxqcard_momDiameter1UP_b2d66cb8_hfsn":"直径上限1","modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momDiameter1UP_b2d66cb8_hfsn/placeHolder":"","modalcontainer_8029_dgmomglhqysbcnxqcard_momDiameter1_7b6251fb_5mlw":"直径下限1","modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momDiameter1_7b6251fb_5mlw/placeHolder":"","modalcontainer_8029_dgmomglhqysbcnxqcard_momDiameter2UP_2d06cc2c_02m4":"直径上限2","modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momDiameter2UP_2d06cc2c_02m4/placeHolder":"","modalcontainer_8029_dgmomglhqysbcnxqcard_momDiameter2_fe3b44b5_c5kd":"直径下限2","modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momDiameter2_fe3b44b5_c5kd/placeHolder":"","modalcontainer_8029_dgmomglhqysbcnxqcard_momBendingRa_3f579a9c_isnx":"弯曲半径","modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momBendingRa_3f579a9c_isnx/placeHolder":"","modalcontainer_8029_dgmomglhqysbcnxqcard_momBendingAn_ad52bc6f_gkwy":"弯曲角度","modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momBendingAn_ad52bc6f_gkwy/placeHolder":"","modalcontainer_8029_dgmomglhqysbcnxqcard_momTactTime_affb21e2_hv4k":"节拍上下限下限","modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momTactTime_affb21e2_hv4k/placeHolder":"","modalcontainer_8029_dgmomglhqysbcnxqcard_momTactTimeUP_3e58b40d_0avw":"节拍上下限上限","modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momTactTimeUP_3e58b40d_0avw/placeHolder":"","modalcontainer_8029_dgmomglhqysbcnxqcard_momMaximumlen1_f8409be9_b8sy":"长度上限1","modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momMaximumlen1_f8409be9_b8sy/placeHolder":"","modalcontainer_8029_dgmomglhqysbcnxqcard_momMaximumlen2_13cb6ef3_gh8s":"长度上限2","modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momMaximumlen2_13cb6ef3_gh8s/placeHolder":"","modalcontainer_8029_dgmomglhqysbcnxqcard_momMinimumlen1_2c7308eb_ddbr":"长度下限1","modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momMinimumlen1_2c7308eb_ddbr/placeHolder":"","modalcontainer_8029_dgmomglhqysbcnxqcard_momMinimumlen2_84772be2_vgag":"长度下限2","modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momMinimumlen2_84772be2_vgag/placeHolder":""}};
export const scope = "";

@Pipe({ name: 'lang' })
export class LangPipe implements PipeTransform {
  constructor(private translate: TranslateService, private http: HttpClient) { }
  transform(key: string, langCode: string, defaultValue?: string, useScope?: boolean) {
    if(useScope === true && scope) {
      key = scope + "_" + key;
    }
    
    const translateValue = this.translate.instant(key);
    if (translateValue == "JitI18nDefaultValue") {
      return defaultValue ? defaultValue : "";
    }

    return translateValue;
  }
}
@Pipe({ name: 'safeHtml' })
export class SafeHtmlPipe implements PipeTransform {
  constructor(private sanitizer: DomSanitizer) { }
  transform(url) {
    if (!url) {
      url = "";
    }
    return this.sanitizer.bypassSecurityTrustResourceUrl(url);
  }
}
@Injectable()
export class LangService {
  constructor(private translate: TranslateService) { }
  transform(key: string, langCode: string, defaultValue?: string, useScope?: boolean) {
    if(useScope === true && scope) {
      key = scope + "_" + key;
    }
    
    const translateValue = this.translate.instant(key);
    if (translateValue == "JitI18nDefaultValue") {
      return defaultValue ? defaultValue : "";
    }

    return translateValue;
  }

  getCurrentLanguage() {
    return this.translate.currentLang;
  }

}

@Injectable()
export class TranslateResolveService implements Resolve<any>{

  constructor(private translate: TranslateService, private http: HttpClient) {
    translate.defaultLang = 'zh-CHS';
    translate.setTranslation('zh-CHS', lang['zh-CHS']);
  }

  resolve(route: ActivatedRouteSnapshot, state: RouterStateSnapshot): Observable<any> {
    let langCode = localStorage.getItem('languageCode');
    if (!langCode) {
      langCode = "zh-CHS";
    }
    if (langCode == "zh-CHS" || (this.translate.defaultLang === langCode && this.translate.currentLoader == createTranslateLoader(this.http,null))) {
      this.translate.setTranslation('zh-CHS', lang['zh-CHS']);
      return of(this.translate[langCode]);
    } else {
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglsymxtsjsbgl-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomglhqysbcn/" + langCode + ".json";
          data.forEach((item) => {
            if (item.category == "i18n" && item.key == versionKey) {
              currentVersion = item.value;
            }
          });
        }

        this.translate.defaultLang = langCode;
        this.translate.currentLang = langCode;
        this.translate.currentLoader = createTranslateLoader(this.http, currentVersion);

    let tran = this.translate.getTranslation(langCode).pipe(catchError(err => {
      console.error("read resource file failed,please check!!! "+ err);
      return of(err);
    }));
    return tran;
      }));
      return httpOb;
    }
  }
}
