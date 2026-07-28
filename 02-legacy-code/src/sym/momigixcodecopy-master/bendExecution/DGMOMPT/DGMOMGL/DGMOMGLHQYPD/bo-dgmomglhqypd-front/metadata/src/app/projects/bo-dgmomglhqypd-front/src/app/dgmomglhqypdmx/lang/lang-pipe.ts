
import { Pipe, PipeTransform, Injectable } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { TranslateHttpLoader } from '@ngx-translate/http-loader';
import { Resolve, ActivatedRouteSnapshot, RouterStateSnapshot } from '@angular/router';
import { Observable, of } from 'rxjs';
import { catchError, switchMap } from "rxjs/operators";
import { HttpClient } from '@angular/common/http';
import { DomSanitizer} from '@angular/platform-browser';
export function createTranslateLoader(http: HttpClient,version:string) {
  let versionSuffix = "";
  if (version) {
    versionSuffix = "?v=" + version;
  }
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglhqypd-front/dgmomglhqypdmx/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomOverdueTime_cee39026_4h6b":"超期时间","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomOverdueTime_cee39026_4h6b/editor/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomOverdueTime_cee39026_mm0b":"超期时间","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomOverdueTime_cee39026_4h6b/editor/DateBox/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomOverdueTime_cee39026_mm0b/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInspectionCode_9f2eb49a_1gvk":"检验编码","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInspectionCode_9f2eb49a_1gvk/editor/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInspectionCode_9f2eb49a_kaw6":"检验编码","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInspectionCode_9f2eb49a_1gvk/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInspectionCode_9f2eb49a_kaw6/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomReservoirArea_MomReservoirAreaName_c1cc9f98_19hg":"库区名称","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirArea_MomReservoirAreaName_c1cc9f98_19hg/editor/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirArea_MomReservoirAreaName_c1cc9f98_ya6e":"库区名称","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirArea_MomReservoirAreaName_c1cc9f98_19hg/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirArea_MomReservoirAreaName_c1cc9f98_ya6e/placeHolder":"","momReservoirArea_MomReservoirArea_MomReservoirAreaName_ec706c0e_meqs":"库区名称","TextBox/momReservoirArea_MomReservoirArea_MomReservoirAreaName_ec706c0e_meqs/placeHolder":"","momReservoirArea_MomReservoirArea_MomReservoirAreaName_786177ab_574l":"库区名称","TextBox/momReservoirArea_MomReservoirArea_MomReservoirAreaName_786177ab_574l/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_6d5b0994_x5m8":"库区名称","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_6d5b0994_x5m8/editor/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_6d5b0994_796r":"库区名称","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_6d5b0994_x5m8/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_6d5b0994_796r/placeHolder":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"盘点明细","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","toolBarItem-xbn4":"报损报溢","main-container":"","like-card-container":"","basic-form-component-ref":"","detail-container":"","detail-section":"","Section/detail-section/mainTitle":"","Section/detail-section/subTitle":"","detail-tab":"","dgmomglsympdmx-tab-page":"盘点任务明细","dgmomglsympdmx-component-ref":"","dgmomglsympdmx-tab-toolbar":"","dgmomglsympdmxAddButton":"新增","dgmomglsympdmxRemoveButton":"删除","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"基本信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","momTaskCode_1e77938f_v67j":"任务编号","TextBox/momTaskCode_1e77938f_v67j/placeHolder":"","momWareHouseId_MomWareHouseId_MomWarehouseName_7f215f22_8v61":"仓库名称","TextBox/momWareHouseId_MomWareHouseId_MomWarehouseName_7f215f22_8v61/placeHolder":"","momReservoirArea_MomReservoirArea_MomReservoirAreaName_972c3084_ypsh":"库区名称","TextBox/momReservoirArea_MomReservoirArea_MomReservoirAreaName_972c3084_ypsh/placeHolder":"","dgmomglsympdmx-component":"","dgmomglsympdmx-component-layout":"","dataGrid_dgmomglsympdmx":"","DataGrid/dataGrid_dgmomglsympdmx/lineNumberTitle":"","DataGrid/dataGrid_dgmomglsympdmx/OperateEditButton":"编辑","DataGrid/dataGrid_dgmomglsympdmx/OperateDeleteButton":"删除","DataGrid/dataGrid_dgmomglsympdmx/OperateColumn":"操作","momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_fce76eb2_cq9v":"物料编码","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_fce76eb2_cq9v/editor/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_fce76eb2_hn2d":"物料编码","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_fce76eb2_cq9v/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_fce76eb2_hn2d/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_6a227890_oh4v":"库区名称","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_6a227890_oh4v/editor/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_6a227890_nh5g":"库区名称","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_6a227890_oh4v/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_6a227890_nh5g/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_51f9f362_jn7k":"物料名称","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_51f9f362_jn7k/editor/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_51f9f362_ts77":"物料名称","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_51f9f362_jn7k/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_51f9f362_ts77/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_f73b7c51_it6a":"规格","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_f73b7c51_it6a/editor/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_f73b7c51_p0i9":"规格","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_f73b7c51_it6a/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_f73b7c51_p0i9/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_a76566ae_2ue2":"牌号","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_a76566ae_2ue2/editor/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_a76566ae_g6mo":"牌号","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_a76566ae_2ue2/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_a76566ae_g6mo/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_b1c42c45_x0zk":"检验编码","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_b1c42c45_x0zk/editor/momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_b1c42c45_9ovc":"检验编码","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_b1c42c45_x0zk/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_b1c42c45_9ovc/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_6e29df5c_dwwr":"有效期","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_6e29df5c_dwwr/editor/momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_6e29df5c_8i1s":"有效期","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_6e29df5c_dwwr/editor/DateBox/momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_6e29df5c_8i1s/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_0a342db1_6soo":"货位","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_0a342db1_6soo/editor/momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_0a342db1_ztwf":"货位","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_0a342db1_6soo/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_0a342db1_ztwf/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_7433d708_vw0d":"实物库存","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_7433d708_vw0d/editor/momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_7433d708_fc8u":"实物库存","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_7433d708_vw0d/editor/NumberSpinner/momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_7433d708_fc8u/placeHolder":"","momInventoryNumber_5d822903_o316":"盘点数量","GridField/momInventoryNumber_5d822903_o316/editor/momInventoryNumber_5d822903_6vm0":"盘点数量","GridField/momInventoryNumber_5d822903_o316/editor/NumberSpinner/momInventoryNumber_5d822903_6vm0/placeHolder":"","momEmployeeId_MomEmployeeId_Name_19aa1a52_rtyt":"盘点人员","GridField/momEmployeeId_MomEmployeeId_Name_19aa1a52_rtyt/editor/momEmployeeId_MomEmployeeId_Name_19aa1a52_rcwi":"盘点人员","GridField/momEmployeeId_MomEmployeeId_Name_19aa1a52_rtyt/editor/TextBox/momEmployeeId_MomEmployeeId_Name_19aa1a52_rcwi/placeHolder":"","momInventoryTime_59293075_z0u1":"盘点时间","GridField/momInventoryTime_59293075_z0u1/editor/momInventoryTime_59293075_alfk":"盘点时间","GridField/momInventoryTime_59293075_z0u1/editor/DateBox/momInventoryTime_59293075_alfk/placeHolder":""}};

@Pipe({ name: 'lang' })
export class LangPipe implements PipeTransform {
  constructor(private translate: TranslateService, private http: HttpClient) { }
  transform(key: string, langCode: string, defaultValue?: string) {
      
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
  transform(key: string, langCode: string, defaultValue?: string) {
    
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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglhqypd-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomglhqypdmx/" + langCode + ".json";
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
