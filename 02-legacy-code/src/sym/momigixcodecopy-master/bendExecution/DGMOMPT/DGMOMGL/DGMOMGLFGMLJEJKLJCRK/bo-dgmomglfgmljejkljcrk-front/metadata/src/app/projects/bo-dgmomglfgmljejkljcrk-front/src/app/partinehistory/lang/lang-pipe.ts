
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglfgmljejkljcrk-front/partinehistory/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momReservoirArea_MomReservoirArea_MomAssignmentGroup_833725d1_y4hj":"所属作业组","GridField/momReservoirArea_MomReservoirArea_MomAssignmentGroup_833725d1_y4hj/editor/momReservoirArea_MomReservoirArea_MomAssignmentGroup_833725d1_7rjm":"所属作业组","GridField/momReservoirArea_MomReservoirArea_MomAssignmentGroup_833725d1_y4hj/editor/TextBox/momReservoirArea_MomReservoirArea_MomAssignmentGroup_833725d1_7rjm/placeHolder":"","button-edit":"编辑","button-save":"保存","button-add":"红冲","modalcontainer_3480":"","EnumField/momDocumentType_f77673b0_a3a0/enumData/1":"报溢入库","momHandledBy_MomHandledBy_Name_cc73fbf8_3ekk":"申请人","TextBox/momHandledBy_MomHandledBy_Name_cc73fbf8_3ekk/placeHolder":"","momCurrentInventory_0d1dc1d0_fyue":"当前库存","GridField/momCurrentInventory_0d1dc1d0_fyue/editor/momCurrentInventory_0d1dc1d0_hn3h":"当前库存","GridField/momCurrentInventory_0d1dc1d0_fyue/editor/NumberSpinner/momCurrentInventory_0d1dc1d0_hn3h/placeHolder":"","momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_379e76bb_o06d":"入库货位","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_379e76bb_o06d/editor/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_379e76bb_w4wd":"入库货位","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_379e76bb_o06d/editor/TextBox/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_379e76bb_w4wd/placeHolder":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"零件入库历史查看","page-header-toolbar":"","button-cancel":"取消","main-container":"","like-card-container":"","basic-form-component-ref":"","detail-container":"","detail-section":"","Section/detail-section/mainTitle":"","Section/detail-section/subTitle":"","detail-tab":"","dgmomljcrkmxsym-tab-page":"零件入库明细","dgmomljcrkmxsym-component-ref":"","dgmomljcrkmxsym-tab-toolbar":"","dgmomljcrkmxsymAddButton":"新增","dgmomljcrkmxsymRemoveButton":"删除","tabToolbarItem-bgui":"红冲","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"","Section/basic-form-section/subTitle":"","basic-form-layout":"","momCode_052c1f61_qx39":"单据编号","TextBox/momCode_052c1f61_qx39/placeHolder":"","momWarehouseId_MomWarehouseId_MomWarehouseName_0923f460_64c7":"仓库名称","TextBox/momWarehouseId_MomWarehouseId_MomWarehouseName_0923f460_64c7/placeHolder":"","momDocumentType_f77673b0_a3a0":"单据类型","EnumField/momDocumentType_f77673b0_a3a0/placeHolder":"","EnumField/momDocumentType_f77673b0_a3a0/enumData/0":"正常入库","EnumField/momDocumentType_f77673b0_a3a0/enumData/2":"正常出库","EnumField/momDocumentType_f77673b0_a3a0/enumData/3":"退库","EnumField/momDocumentType_f77673b0_a3a0/enumData/4":"报损入库","EnumField/momDocumentType_f77673b0_a3a0/enumData/5":"报溢入库","momDocumentTime_8aa5f7af_vyiq":"单据时间","DateBox/momDocumentTime_8aa5f7af_vyiq/placeHolder":"","momProductionPlan_MomProductionPlan_momJobNumber_3fd09d59_qia0":"工号","TextBox/momProductionPlan_MomProductionPlan_momJobNumber_3fd09d59_qia0/placeHolder":"","momProductionPlan_MomProductionPlan_momPartsDrawingNumber_b066c7dc_g1tw":"部件图号","TextBox/momProductionPlan_MomProductionPlan_momPartsDrawingNumber_b066c7dc_g1tw/placeHolder":"","momProductionPlan_MomProductionPlan_momPartsDrawingName_ea8dc5ea_l4ei":"部件名称","TextBox/momProductionPlan_MomProductionPlan_momPartsDrawingName_ea8dc5ea_l4ei/placeHolder":"","momNotes_a495f77b_zncm":"备注","MultiTextBox/momNotes_a495f77b_zncm/placeHolder":"","dgmomljcrkmxsym-component":"","dgmomljcrkmxsym-component-layout":"","dataGrid_dgmomljcrkmxsym":"","DataGrid/dataGrid_dgmomljcrkmxsym/lineNumberTitle":"","DataGrid/dataGrid_dgmomljcrkmxsym/OperateEditButton":"编辑","DataGrid/dataGrid_dgmomljcrkmxsym/OperateDeleteButton":"删除","DataGrid/dataGrid_dgmomljcrkmxsym/OperateColumn":"操作","momPartList_MomPartList_CompName_206bc2aa_uw8h":"零件名称","GridField/momPartList_MomPartList_CompName_206bc2aa_uw8h/editor/momPartList_MomPartList_CompName_206bc2aa_0w8z":"零件名称","GridField/momPartList_MomPartList_CompName_206bc2aa_uw8h/editor/TextBox/momPartList_MomPartList_CompName_206bc2aa_0w8z/placeHolder":"","momPartList_MomPartList_Drawing_c393e8cc_dve6":"零件图号","GridField/momPartList_MomPartList_Drawing_c393e8cc_dve6/editor/momPartList_MomPartList_Drawing_c393e8cc_fg4d":"零件图号","GridField/momPartList_MomPartList_Drawing_c393e8cc_dve6/editor/TextBox/momPartList_MomPartList_Drawing_c393e8cc_fg4d/placeHolder":"","momPartList_MomPartList_Mrl_07ac71fd_i2i4":"材料","GridField/momPartList_MomPartList_Mrl_07ac71fd_i2i4/editor/momPartList_MomPartList_Mrl_07ac71fd_fff5":"材料","GridField/momPartList_MomPartList_Mrl_07ac71fd_i2i4/editor/TextBox/momPartList_MomPartList_Mrl_07ac71fd_fff5/placeHolder":"","momNumber_42c93308_34qi":"数量","GridField/momNumber_42c93308_34qi/editor/momNumber_42c93308_3in0":"数量","GridField/momNumber_42c93308_34qi/editor/NumberSpinner/momNumber_42c93308_3in0/placeHolder":"","momPartList_MomPartList_SingleWeight_36260fb6_ml84":"重量/kg","GridField/momPartList_MomPartList_SingleWeight_36260fb6_ml84/editor/momPartList_MomPartList_SingleWeight_36260fb6_0fzw":"重量/kg","GridField/momPartList_MomPartList_SingleWeight_36260fb6_ml84/editor/TextBox/momPartList_MomPartList_SingleWeight_36260fb6_0fzw/placeHolder":"","momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_a5c95897_w9y0":"入库货位","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_a5c95897_w9y0/editor/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_a5c95897_hc0e":"入库货位","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_a5c95897_w9y0/editor/TextBox/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_a5c95897_hc0e/placeHolder":"","momReservoirArea_MomReservoirArea_MomReservoirAreaName_8f51f7c6_89yf":"入库库区","GridField/momReservoirArea_MomReservoirArea_MomReservoirAreaName_8f51f7c6_89yf/editor/momReservoirArea_MomReservoirArea_MomReservoirAreaName_8f51f7c6_znrx":"入库库区","GridField/momReservoirArea_MomReservoirArea_MomReservoirAreaName_8f51f7c6_89yf/editor/TextBox/momReservoirArea_MomReservoirArea_MomReservoirAreaName_8f51f7c6_znrx/placeHolder":"","momBoxNo_332e73d0_8aze":"箱号","GridField/momBoxNo_332e73d0_8aze/editor/momBoxNo_332e73d0_r3le":"箱号","GridField/momBoxNo_332e73d0_8aze/editor/TextBox/momBoxNo_332e73d0_r3le/placeHolder":"","momNotes_15716e25_u46i":"备注","GridField/momNotes_15716e25_u46i/editor/momNotes_15716e25_hjdc":"备注","GridField/momNotes_15716e25_u46i/editor/MultiTextBox/momNotes_15716e25_hjdc/placeHolder":"","momFlag_a66c6810_lmo8":"红冲后新数据的id","GridField/momFlag_a66c6810_lmo8/editor/momFlag_a66c6810_c32z":"红冲后新数据的id","GridField/momFlag_a66c6810_lmo8/editor/TextBox/momFlag_a66c6810_c32z/placeHolder":""}};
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
          const versionKey = "partinehistory/" + langCode + ".json";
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
