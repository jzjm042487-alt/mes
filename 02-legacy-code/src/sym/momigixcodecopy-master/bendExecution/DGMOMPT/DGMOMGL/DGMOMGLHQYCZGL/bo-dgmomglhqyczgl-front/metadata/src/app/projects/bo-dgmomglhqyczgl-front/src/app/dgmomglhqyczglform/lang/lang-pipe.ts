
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyczgl-front/dgmomglhqyczglform/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"button-edit":"编辑","button-view":"查看","button-data-export":"导出","momWorkshop_96bf998a_q8p9":"所属车间","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/e46fac04-0f50-481c-84f6-8471648aaa56":"主键","QueryScheme/query-scheme-1/e46fac04-0f50-481c-84f6-8471648aaa56/placeHolder":"","QueryScheme/query-scheme-1/12c6ad21-8ed2-4c76-b117-c8460a1e34ca":"版本","QueryScheme/query-scheme-1/12c6ad21-8ed2-4c76-b117-c8460a1e34ca/placeHolder":"","QueryScheme/query-scheme-1/620ab94d-1030-493f-bf2b-e7e008c6ea3a":"材料分类","QueryScheme/query-scheme-1/620ab94d-1030-493f-bf2b-e7e008c6ea3a/placeHolder":"","QueryScheme/query-scheme-1/620ab94d-1030-493f-bf2b-e7e008c6ea3a/control/help/dialogTitle":"","QueryScheme/query-scheme-1/4d70a2ae-ec2d-4e6f-89b5-234ceea5aa19":"材料类型","QueryScheme/query-scheme-1/4d70a2ae-ec2d-4e6f-89b5-234ceea5aa19/placeHolder":"","QueryScheme/query-scheme-1/4d70a2ae-ec2d-4e6f-89b5-234ceea5aa19/control/enumValues/0":"合金钢","QueryScheme/query-scheme-1/4d70a2ae-ec2d-4e6f-89b5-234ceea5aa19/control/enumValues/1":"非合金钢","QueryScheme/query-scheme-1/b40f269b-4638-40f4-8d2d-481367df93ad":"材质","QueryScheme/query-scheme-1/b40f269b-4638-40f4-8d2d-481367df93ad/placeHolder":"","QueryScheme/query-scheme-1/96bf998a-63b6-46c9-b699-100fe258d61e":"所属车间","QueryScheme/query-scheme-1/96bf998a-63b6-46c9-b699-100fe258d61e/placeHolder":"","QueryScheme/query-scheme-1/fa3ce510-3cdd-4507-944b-f8ca2a522cd9":"主键","QueryScheme/query-scheme-1/fa3ce510-3cdd-4507-944b-f8ca2a522cd9/placeHolder":"","QueryScheme/query-scheme-1/b72c7f14-ec15-46a7-8d95-e89f49f72af0":"工厂名称","QueryScheme/query-scheme-1/b72c7f14-ec15-46a7-8d95-e89f49f72af0/placeHolder":"","QueryScheme/query-scheme-1/b72c7f14-ec15-46a7-8d95-e89f49f72af0/control/help/dialogTitle":"","QueryScheme/query-scheme-1/2afd6c61-ad70-4755-80e3-e473b31e6458":"牌号","QueryScheme/query-scheme-1/2afd6c61-ad70-4755-80e3-e473b31e6458/placeHolder":"","QueryScheme/query-scheme-1/c30a6d17-4574-47f5-95a7-178b291f0266":"备注","QueryScheme/query-scheme-1/c30a6d17-4574-47f5-95a7-178b291f0266/placeHolder":"","QueryScheme/query-scheme-1/7211d1f5-4449-4018-8f98-8fcbfeed12bd":"备用字段1","QueryScheme/query-scheme-1/7211d1f5-4449-4018-8f98-8fcbfeed12bd/placeHolder":"","QueryScheme/query-scheme-1/f0a43af2-e3ac-46cf-95ae-d3fe8bd7b224":"备用字段2","QueryScheme/query-scheme-1/f0a43af2-e3ac-46cf-95ae-d3fe8bd7b224/placeHolder":"","QueryScheme/query-scheme-1/a3706506-af9c-41fe-a53a-34192f3c02d8":"备用字段3","QueryScheme/query-scheme-1/a3706506-af9c-41fe-a53a-34192f3c02d8/placeHolder":"","QueryScheme/query-scheme-1/de37ad15-2580-48e9-8553-1f7e3d61dc9d":"备用字段4","QueryScheme/query-scheme-1/de37ad15-2580-48e9-8553-1f7e3d61dc9d/placeHolder":"","QueryScheme/query-scheme-1/ee13bce9-9e31-4c8e-843a-1d0b8a0e8c7f":"备用字段5","QueryScheme/query-scheme-1/ee13bce9-9e31-4c8e-843a-1d0b8a0e8c7f/placeHolder":"","QueryScheme/query-scheme-1/235a9913-c656-4059-b8e2-324c0b7445d4":"备用字段6","QueryScheme/query-scheme-1/235a9913-c656-4059-b8e2-324c0b7445d4/placeHolder":"","QueryScheme/query-scheme-1/361682f1-0326-40da-830a-b9c47d12569f":"备用字段7","QueryScheme/query-scheme-1/361682f1-0326-40da-830a-b9c47d12569f/placeHolder":"","QueryScheme/query-scheme-1/07b18b63-fedf-4626-aab4-e7d9de6e8727":"备用字段8","QueryScheme/query-scheme-1/07b18b63-fedf-4626-aab4-e7d9de6e8727/placeHolder":"","QueryScheme/query-scheme-1/b57cfa25-fe6e-4a37-876e-e81b3e4ab519":"备用字段9","QueryScheme/query-scheme-1/b57cfa25-fe6e-4a37-876e-e81b3e4ab519/placeHolder":"","QueryScheme/query-scheme-1/f1c34315-7eee-4cd1-8c00-dcf9dd75d080":"备用字段10","QueryScheme/query-scheme-1/f1c34315-7eee-4cd1-8c00-dcf9dd75d080/placeHolder":"","QueryScheme/query-scheme-1/bcb22abf-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/bcb22abf-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/bcb22abf-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/bcb22abf-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/bcb22abf-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/bcb22abf-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/bcb22abf-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/bcb22abf-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/ad481aef-7097-49fa-b6c2-9989bf34d456":"是否弃用(0:否，1: 是)","QueryScheme/query-scheme-1/ad481aef-7097-49fa-b6c2-9989bf34d456/placeHolder":"","QueryScheme/query-scheme-1/4bed25b7-6d25-423e-b557-ca96ee904619":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/4bed25b7-6d25-423e-b557-ca96ee904619/placeHolder":"","momHardnessTop_172454e0_59bi":"硬度值上限","momHardnessBot_bbed516a_fvu4":"硬度值下限","momHardnessBc_22a4180e_ioww":"硬度补偿值","root-component":"","root-layout":"","query-scheme-container-yf35":"","Section/query-scheme-container-yf35/mainTitle":"","Section/query-scheme-container-yf35/subTitle":"","query-scheme-yf35":"默认筛选方案","QueryScheme/query-scheme-yf35/filterText":"筛选","QueryScheme/query-scheme-yf35/620ab94d-1030-493f-bf2b-e7e008c6ea3a":"材料分类","QueryScheme/query-scheme-yf35/620ab94d-1030-493f-bf2b-e7e008c6ea3a/placeHolder":"","QueryScheme/query-scheme-yf35/b72c7f14-ec15-46a7-8d95-e89f49f72af0":"工厂名称","QueryScheme/query-scheme-yf35/b72c7f14-ec15-46a7-8d95-e89f49f72af0/placeHolder":"","QueryScheme/query-scheme-yf35/4d70a2ae-ec2d-4e6f-89b5-234ceea5aa19":"材料类型","QueryScheme/query-scheme-yf35/4d70a2ae-ec2d-4e6f-89b5-234ceea5aa19/placeHolder":"","QueryScheme/query-scheme-yf35/4d70a2ae-ec2d-4e6f-89b5-234ceea5aa19/control/enumValues/0":"合金钢","QueryScheme/query-scheme-yf35/4d70a2ae-ec2d-4e6f-89b5-234ceea5aa19/control/enumValues/1":"非合金钢","QueryScheme/query-scheme-yf35/b40f269b-4638-40f4-8d2d-481367df93ad":"材质","QueryScheme/query-scheme-yf35/b40f269b-4638-40f4-8d2d-481367df93ad/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"材质管理表单","page-header-toolbar":"","button-add":"新增","toolBarItem-sg1c":"编辑","button-delete":"删除","button-data-import":"导入","page-main":"","modalcontainer_8888":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momMaterialPage_620ab94d_lp3o":"材料分类","momMaterialType_4d70a2ae_6sx3":"材料类型","GridField/momMaterialType_4d70a2ae_6sx3/enumData/0":"合金钢","GridField/momMaterialType_4d70a2ae_6sx3/enumData/1":"非合金钢","momMaterialQuality_b40f269b_auta":"材质","momWorkshop_MomWorkshop_MomFactoryName_b72c7f14_fb74":"所属车间","momMark_2afd6c61_zvxw":"牌号","momGroove_94049d89_60am":"坡口","momSpecifiCations_7740fc65_iglm":"规格","momYTHMaterial_269c783f_47tj":"一体化材质","momIsYDCheck_b4d35ac9_n5ij":"是否硬度检测","GridField/momIsYDCheck_b4d35ac9_n5ij/enumData/0":"否","GridField/momIsYDCheck_b4d35ac9_n5ij/enumData/1":"是","momCreateEdit_CreatedBy_bcb22abf_rk54":"创建人","momCreateEdit_CreatedOn_bcb22abf_hxac":"创建时间","momCreateEdit_LastChangedBy_bcb22abf_wf91":"最后修改人","momCreateEdit_LastChangedOn_bcb22abf_k47q":"最后修改时间","modalcontainer_8888_dgmomglhqyczglwhform_TextBox/momMaterialPage_fc693282_w4h8/placeHolder":"","modalcontainer_8888_dgmomglhqyczglwhform_TextBox/momWorkshop_MomWorkshop_MomFactoryName_d3fb4bd9_rbcj/placeHolder":"","modalcontainer_8888_dgmomglhqyczglwhform_root-component":"","modalcontainer_8888_dgmomglhqyczglwhform_root-layout":"","modalcontainer_8888_dgmomglhqyczglwhform_page-layout":"","modalcontainer_8888_dgmomglhqyczglwhform_page-container":"","modalcontainer_8888_dgmomglhqyczglwhform_page-header":"","modalcontainer_8888_dgmomglhqyczglwhform_header-nav":"","modalcontainer_8888_dgmomglhqyczglwhform_header-title-container":"","modalcontainer_8888_dgmomglhqyczglwhform_page-header-title":"","modalcontainer_8888_dgmomglhqyczglwhform_title":"材质管理维护表单","modalcontainer_8888_dgmomglhqyczglwhform_page-header-toolbar":"","modalcontainer_8888_dgmomglhqyczglwhform_button-add":"新增","modalcontainer_8888_dgmomglhqyczglwhform_button-edit":"编辑","modalcontainer_8888_dgmomglhqyczglwhform_basic-form-component-ref":"","modalcontainer_8888_dgmomglhqyczglwhform_footer-buttons":"","modalcontainer_8888_dgmomglhqyczglwhform_button-save":"保存","modalcontainer_8888_dgmomglhqyczglwhform_button-cancel":"取消","modalcontainer_8888_dgmomglhqyczglwhform_basic-form-component":"","modalcontainer_8888_dgmomglhqyczglwhform_basic-form-section":"","modalcontainer_8888_dgmomglhqyczglwhform_Section/basic-form-section/mainTitle":"填报信息","modalcontainer_8888_dgmomglhqyczglwhform_Section/basic-form-section/subTitle":"","modalcontainer_8888_dgmomglhqyczglwhform_basic-form-layout":"","modalcontainer_8888_dgmomglhqyczglwhform_momMaterialPage_fc693282_w4h8":"材料分类","modalcontainer_8888_dgmomglhqyczglwhform_LookupEdit/momMaterialPage_fc693282_w4h8/placeHolder":"","modalcontainer_8888_dgmomglhqyczglwhform_LookupEdit/momMaterialPage_fc693282_w4h8/dialogTitle":"","modalcontainer_8888_dgmomglhqyczglwhform_momMaterialType_641f9b58_kkel":"材料类型","modalcontainer_8888_dgmomglhqyczglwhform_EnumField/momMaterialType_641f9b58_kkel/placeHolder":"","modalcontainer_8888_dgmomglhqyczglwhform_EnumField/momMaterialType_641f9b58_kkel/enumData/0":"合金钢","modalcontainer_8888_dgmomglhqyczglwhform_EnumField/momMaterialType_641f9b58_kkel/enumData/1":"非合金钢","modalcontainer_8888_dgmomglhqyczglwhform_momMaterialQuality_2acf8892_9bl9":"材质","modalcontainer_8888_dgmomglhqyczglwhform_TextBox/momMaterialQuality_2acf8892_9bl9/placeHolder":"","modalcontainer_8888_dgmomglhqyczglwhform_momWorkshop_MomWorkshop_MomFactoryName_d3fb4bd9_rbcj":"所属车间","modalcontainer_8888_dgmomglhqyczglwhform_LookupEdit/momWorkshop_MomWorkshop_MomFactoryName_d3fb4bd9_rbcj/placeHolder":"","modalcontainer_8888_dgmomglhqyczglwhform_LookupEdit/momWorkshop_MomWorkshop_MomFactoryName_d3fb4bd9_rbcj/dialogTitle":"","modalcontainer_8888_dgmomglhqyczglwhform_momMark_c343704b_1ibd":"牌号","modalcontainer_8888_dgmomglhqyczglwhform_TextBox/momMark_c343704b_1ibd/placeHolder":"","modalcontainer_8888_dgmomglhqyczglwhform_momSpecifiCations_b656f7af_jzt5":"规格","modalcontainer_8888_dgmomglhqyczglwhform_TextBox/momSpecifiCations_b656f7af_jzt5/placeHolder":"","modalcontainer_8888_dgmomglhqyczglwhform_momGroove_0a79c11d_8x9z":"坡口","modalcontainer_8888_dgmomglhqyczglwhform_TextBox/momGroove_0a79c11d_8x9z/placeHolder":"","modalcontainer_8888_dgmomglhqyczglwhform_momYTHMaterial_4edd080e_c42i":"一体化材质","modalcontainer_8888_dgmomglhqyczglwhform_TextBox/momYTHMaterial_4edd080e_c42i/placeHolder":"","modalcontainer_8888_dgmomglhqyczglwhform_momIsYDCheck_db38b8bd_b2nb":"是否硬度检测","modalcontainer_8888_dgmomglhqyczglwhform_RadioGroup/momIsYDCheck_db38b8bd_b2nb/0":"否","modalcontainer_8888_dgmomglhqyczglwhform_RadioGroup/momIsYDCheck_db38b8bd_b2nb/1":"是","modalcontainer_8888_dgmomglhqyczglwhform_momHardnessTop_a3e00ce0_gbme":"硬度值上限","modalcontainer_8888_dgmomglhqyczglwhform_NumberSpinner/momHardnessTop_a3e00ce0_gbme/placeHolder":"","modalcontainer_8888_dgmomglhqyczglwhform_momHardnessBot_2badfb44_g1ec":"硬度值下限","modalcontainer_8888_dgmomglhqyczglwhform_NumberSpinner/momHardnessBot_2badfb44_g1ec/placeHolder":"","modalcontainer_8888_dgmomglhqyczglwhform_momHardnessBc_05d80b4e_u4ku":"硬度补偿值","modalcontainer_8888_dgmomglhqyczglwhform_NumberSpinner/momHardnessBc_05d80b4e_u4ku/placeHolder":""}};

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
          const versionKey = "dgmomglhqyczglform/" + langCode + ".json";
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
