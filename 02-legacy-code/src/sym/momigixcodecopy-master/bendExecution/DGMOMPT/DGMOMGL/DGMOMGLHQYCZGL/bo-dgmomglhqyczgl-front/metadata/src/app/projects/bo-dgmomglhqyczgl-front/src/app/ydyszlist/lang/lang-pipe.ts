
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyczgl-front/ydyszlist/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momWallThickness_fa4000a4_rfpg":"壁厚","momWallThickness_fa4000a4_wn9q":"壁厚","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"材质补偿","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","main-container":"","content-splitter":"","content-list":"","left-data-grid-component-ref":"","content-main":"","right-data-grid-component-ref":"","modalcontainer_1186":"","left-data-grid-component":"","left-data-grid-section":"","Section/left-data-grid-section/mainTitle":"","Section/left-data-grid-section/subTitle":"","list-filter-container-3n03":"","list-filter-3n03":"","ListFilter/list-filter-3n03/dbc5b32c-caf8-4e30-9237-88fc83b32c1a":"工号","ListFilter/list-filter-3n03/dbc5b32c-caf8-4e30-9237-88fc83b32c1a/placeHolder":"","ListFilter/list-filter-3n03/d155b138-3b6c-4667-974e-e679484d2472":"材质","ListFilter/list-filter-3n03/d155b138-3b6c-4667-974e-e679484d2472/placeHolder":"","left-data-grid":"","DataGrid/left-data-grid/lineNumberTitle":"","DataGrid/left-data-grid/OperateEditButton":"编辑","DataGrid/left-data-grid/OperateDeleteButton":"删除","DataGrid/left-data-grid/OperateColumn":"操作","momCZGLID_MomCZGLID_MomMaterialQuality_d155b138_a29l":"材质","momOutsideDiameter_57f657d2_ajki":"规格","momJobNumber_dbc5b32c_6lgg":"工号","momHardnessTop_5eec2506_yz4t":"硬度值上限","momHardnessBot_eed2fb92_llm9":"硬度值下限","momHardnessBc_fb315cf9_0pvr":"补偿值","momCreateEdit_CreatedBy_368dd405_p2f2":"创建人","momCreateEdit_CreatedOn_368dd405_cxd8":"创建时间","momCreateEdit_LastChangedBy_368dd405_aamg":"最后修改人","momCreateEdit_LastChangedOn_368dd405_wl1p":"最后修改时间","right-data-grid-component":"","right-data-grid-section":"","Section/right-data-grid-section/mainTitle":"","Section/right-data-grid-section/subTitle":"","right-data-grid":"","DataGrid/right-data-grid/lineNumberTitle":"","DataGrid/right-data-grid/OperateEditButton":"编辑","DataGrid/right-data-grid/OperateDeleteButton":"删除","DataGrid/right-data-grid/OperateColumn":"操作","momEquipmentName_02b03bec_7g76":"设备名称","momOriginalValue_6d9e8879_8smj":"原始值","momCreateEdit_CreatedBy_7570e574_7wby":"创建人","momCreateEdit_CreatedOn_7570e574_7n5a":"创建时间","momCreateEdit_LastChangedBy_7570e574_7989":"最后修改人","momCreateEdit_LastChangedOn_7570e574_46rx":"最后修改时间","modalcontainer_1186_ydyszwh_TextBox/momCZGLID_MomCZGLID_MomMaterialQuality_bc065ba0_bb8s/placeHolder":"","modalcontainer_1186_ydyszwh_TextBox/momJobNumber_153ddf27_1ti1/placeHolder":"","modalcontainer_1186_ydyszwh_root-component":"","modalcontainer_1186_ydyszwh_root-layout":"","modalcontainer_1186_ydyszwh_page-header":"","modalcontainer_1186_ydyszwh_header-nav":"","modalcontainer_1186_ydyszwh_header-title-container":"","modalcontainer_1186_ydyszwh_page-header-title":"","modalcontainer_1186_ydyszwh_title":"材质补偿弹窗","modalcontainer_1186_ydyszwh_page-header-toolbar":"","modalcontainer_1186_ydyszwh_button-add":"新增","modalcontainer_1186_ydyszwh_button-edit":"编辑","modalcontainer_1186_ydyszwh_button-save":"保存","modalcontainer_1186_ydyszwh_button-cancel":"取消","modalcontainer_1186_ydyszwh_main-container":"","modalcontainer_1186_ydyszwh_like-card-container":"","modalcontainer_1186_ydyszwh_basic-form-component-ref":"","modalcontainer_1186_ydyszwh_detail-container":"","modalcontainer_1186_ydyszwh_detail-section":"","modalcontainer_1186_ydyszwh_Section/detail-section/mainTitle":"","modalcontainer_1186_ydyszwh_Section/detail-section/subTitle":"","modalcontainer_1186_ydyszwh_detail-tab":"","modalcontainer_1186_ydyszwh_dgmomglsymydyszmx-tab-page":"硬度原始值明细表","modalcontainer_1186_ydyszwh_dgmomglsymydyszmx-component-ref":"","modalcontainer_1186_ydyszwh_dgmomglsymydyszmx-tab-toolbar":"","modalcontainer_1186_ydyszwh_dgmomglsymydyszmxAddButton":"新增","modalcontainer_1186_ydyszwh_dgmomglsymydyszmxRemoveButton":"删除","modalcontainer_1186_ydyszwh_basic-form-component":"","modalcontainer_1186_ydyszwh_basic-form-section":"","modalcontainer_1186_ydyszwh_Section/basic-form-section/mainTitle":"基本信息","modalcontainer_1186_ydyszwh_Section/basic-form-section/subTitle":"","modalcontainer_1186_ydyszwh_basic-form-layout":"","modalcontainer_1186_ydyszwh_momCZGLID_MomCZGLID_MomMaterialQuality_bc065ba0_bb8s":"材质","modalcontainer_1186_ydyszwh_LookupEdit/momCZGLID_MomCZGLID_MomMaterialQuality_bc065ba0_bb8s/placeHolder":"","modalcontainer_1186_ydyszwh_LookupEdit/momCZGLID_MomCZGLID_MomMaterialQuality_bc065ba0_bb8s/dialogTitle":"","modalcontainer_1186_ydyszwh_momOutsideDiameter_6765a78b_r8z8":"外径","modalcontainer_1186_ydyszwh_NumberSpinner/momOutsideDiameter_6765a78b_r8z8/placeHolder":"","modalcontainer_1186_ydyszwh_momWallThickness_c2249503_4ppg":"壁厚","modalcontainer_1186_ydyszwh_NumberSpinner/momWallThickness_c2249503_4ppg/placeHolder":"","modalcontainer_1186_ydyszwh_momHardnessBc_c0587ab3_14cr":"补偿值","modalcontainer_1186_ydyszwh_NumberSpinner/momHardnessBc_c0587ab3_14cr/placeHolder":"","modalcontainer_1186_ydyszwh_momHardnessBot_f29ea101_0vi4":"硬度值下限","modalcontainer_1186_ydyszwh_NumberSpinner/momHardnessBot_f29ea101_0vi4/placeHolder":"","modalcontainer_1186_ydyszwh_momHardnessTop_cbad7499_uxgm":"硬度值上限","modalcontainer_1186_ydyszwh_NumberSpinner/momHardnessTop_cbad7499_uxgm/placeHolder":"","modalcontainer_1186_ydyszwh_momJobNumber_153ddf27_1ti1":"工号","modalcontainer_1186_ydyszwh_LookupEdit/momJobNumber_153ddf27_1ti1/placeHolder":"","modalcontainer_1186_ydyszwh_LookupEdit/momJobNumber_153ddf27_1ti1/dialogTitle":"","modalcontainer_1186_ydyszwh_dgmomglsymydyszmx-component":"","modalcontainer_1186_ydyszwh_dgmomglsymydyszmx-component-layout":"","modalcontainer_1186_ydyszwh_dataGrid_dgmomglsymydyszmx":"","modalcontainer_1186_ydyszwh_DataGrid/dataGrid_dgmomglsymydyszmx/lineNumberTitle":"","modalcontainer_1186_ydyszwh_DataGrid/dataGrid_dgmomglsymydyszmx/OperateEditButton":"编辑","modalcontainer_1186_ydyszwh_DataGrid/dataGrid_dgmomglsymydyszmx/OperateDeleteButton":"删除","modalcontainer_1186_ydyszwh_DataGrid/dataGrid_dgmomglsymydyszmx/OperateColumn":"操作","modalcontainer_1186_ydyszwh_momEquipmentName_ea58a912_8mr0":"设备名称","modalcontainer_1186_ydyszwh_GridField/momEquipmentName_ea58a912_8mr0/editor/momEquipmentName_ea58a912_vkn8":"设备名称","modalcontainer_1186_ydyszwh_GridField/momEquipmentName_ea58a912_8mr0/editor/TextBox/momEquipmentName_ea58a912_vkn8/placeHolder":"","modalcontainer_1186_ydyszwh_momOriginalValue_f8699d4f_h5ij":"原始值","modalcontainer_1186_ydyszwh_GridField/momOriginalValue_f8699d4f_h5ij/editor/momOriginalValue_f8699d4f_3lwd":"原始值","modalcontainer_1186_ydyszwh_GridField/momOriginalValue_f8699d4f_h5ij/editor/NumberSpinner/momOriginalValue_f8699d4f_3lwd/placeHolder":""}};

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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyczgl-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "ydyszlist/" + langCode + ".json";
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
