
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglfgmljejkljcrk-front/partouthistory/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"button-edit":"编辑","button-save":"保存","button-cancel":"取消","dgmomljcrkmxsymAddButton":"新增","tabToolbarItem-685d":"按钮","tabToolbarItem-pxb5":"按钮3","EnumField/momDocumentType_64892d15_4lpx/enumData/1":"报溢入库","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"零件出库历史查看","page-header-toolbar":"","button-add":"取消","main-container":"","like-card-container":"","basic-form-component-ref":"","detail-container":"","detail-section":"","Section/detail-section/mainTitle":"","Section/detail-section/subTitle":"","detail-tab":"","dgmomljcrkmxsym-tab-page":"零件出库明细","dgmomljcrkmxsym-component-ref":"","dgmomljcrkmxsym-tab-toolbar":"","dgmomljcrkmxsymRemoveButton":"红冲","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"","Section/basic-form-section/subTitle":"","basic-form-layout":"","momOutCode_d591f2ca_0xyv":"出库单据编号","TextBox/momOutCode_d591f2ca_0xyv/placeHolder":"","momWarehouseId_MomWarehouseId_MomWarehouseName_15b3493a_1kor":"仓库名称","TextBox/momWarehouseId_MomWarehouseId_MomWarehouseName_15b3493a_1kor/placeHolder":"","momDocumentType_64892d15_4lpx":"单据类型","EnumField/momDocumentType_64892d15_4lpx/placeHolder":"","EnumField/momDocumentType_64892d15_4lpx/enumData/0":"正常入库","EnumField/momDocumentType_64892d15_4lpx/enumData/2":"正常出库","EnumField/momDocumentType_64892d15_4lpx/enumData/3":"退库","EnumField/momDocumentType_64892d15_4lpx/enumData/4":"报损入库","EnumField/momDocumentType_64892d15_4lpx/enumData/5":"报溢入库","momHandledBy_MomHandledBy_Name_9503d16d_gs6r":"申请人","TextBox/momHandledBy_MomHandledBy_Name_9503d16d_gs6r/placeHolder":"","momProductionPlan_MomProductionPlan_momJobNumber_870ce1bb_rr2u":"工号","TextBox/momProductionPlan_MomProductionPlan_momJobNumber_870ce1bb_rr2u/placeHolder":"","momProductionPlan_MomProductionPlan_momPartsDrawingNumber_01b74012_to9r":"部件图号","TextBox/momProductionPlan_MomProductionPlan_momPartsDrawingNumber_01b74012_to9r/placeHolder":"","momProductionPlan_MomProductionPlan_momPartsDrawingName_d6541448_cftt":"部件名称","TextBox/momProductionPlan_MomProductionPlan_momPartsDrawingName_d6541448_cftt/placeHolder":"","momNotes_fb2b3bc9_ns8d":"备注","MultiTextBox/momNotes_fb2b3bc9_ns8d/placeHolder":"","dgmomljcrkmxsym-component":"","dgmomljcrkmxsym-component-layout":"","dataGrid_dgmomljcrkmxsym":"","DataGrid/dataGrid_dgmomljcrkmxsym/lineNumberTitle":"","DataGrid/dataGrid_dgmomljcrkmxsym/OperateEditButton":"编辑","DataGrid/dataGrid_dgmomljcrkmxsym/OperateDeleteButton":"删除","DataGrid/dataGrid_dgmomljcrkmxsym/OperateColumn":"操作","momPartList_MomPartList_Drawing_7acb2b84_3mcn":"零件图号","GridField/momPartList_MomPartList_Drawing_7acb2b84_3mcn/editor/momPartList_MomPartList_Drawing_7acb2b84_1cc5":"零件图号","GridField/momPartList_MomPartList_Drawing_7acb2b84_3mcn/editor/TextBox/momPartList_MomPartList_Drawing_7acb2b84_1cc5/placeHolder":"","momPartList_MomPartList_CompName_26c6cef0_ktty":"零件名称","GridField/momPartList_MomPartList_CompName_26c6cef0_ktty/editor/momPartList_MomPartList_CompName_26c6cef0_x05d":"零件名称","GridField/momPartList_MomPartList_CompName_26c6cef0_ktty/editor/TextBox/momPartList_MomPartList_CompName_26c6cef0_x05d/placeHolder":"","momPartList_MomPartList_Mrl_e695d1e5_b0po":"材料","GridField/momPartList_MomPartList_Mrl_e695d1e5_b0po/editor/momPartList_MomPartList_Mrl_e695d1e5_hqba":"材料","GridField/momPartList_MomPartList_Mrl_e695d1e5_b0po/editor/TextBox/momPartList_MomPartList_Mrl_e695d1e5_hqba/placeHolder":"","momCurrentInventory_5856ce0f_gwqc":"当前库存","GridField/momCurrentInventory_5856ce0f_gwqc/editor/momCurrentInventory_5856ce0f_apgi":"当前库存","GridField/momCurrentInventory_5856ce0f_gwqc/editor/NumberSpinner/momCurrentInventory_5856ce0f_apgi/placeHolder":"","momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_94f6476e_bz0c":"货位","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_94f6476e_bz0c/editor/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_94f6476e_evhq":"货位","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_94f6476e_bz0c/editor/TextBox/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_94f6476e_evhq/placeHolder":"","momReservoirArea_MomReservoirArea_MomReservoirAreaName_e3facedf_ru8p":"库区名称","GridField/momReservoirArea_MomReservoirArea_MomReservoirAreaName_e3facedf_ru8p/editor/momReservoirArea_MomReservoirArea_MomReservoirAreaName_e3facedf_e0y7":"库区名称","GridField/momReservoirArea_MomReservoirArea_MomReservoirAreaName_e3facedf_ru8p/editor/TextBox/momReservoirArea_MomReservoirArea_MomReservoirAreaName_e3facedf_e0y7/placeHolder":"","momNumber_bba3f548_37m7":"出库数量","GridField/momNumber_bba3f548_37m7/editor/momNumber_bba3f548_y8fd":"出库数量","GridField/momNumber_bba3f548_37m7/editor/NumberSpinner/momNumber_bba3f548_y8fd/placeHolder":"","momBoxNo_5b02fc5c_1sy5":"箱号","GridField/momBoxNo_5b02fc5c_1sy5/editor/momBoxNo_5b02fc5c_ivc7":"箱号","GridField/momBoxNo_5b02fc5c_1sy5/editor/TextBox/momBoxNo_5b02fc5c_ivc7/placeHolder":"","momNotes_a9df10f5_a5js":"备注","GridField/momNotes_a9df10f5_a5js/editor/momNotes_a9df10f5_1rvx":"备注","GridField/momNotes_a9df10f5_a5js/editor/MultiTextBox/momNotes_a9df10f5_1rvx/placeHolder":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglfgmljejkljcrk-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "partouthistory/" + langCode + ".json";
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
