
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, FORM_METADATA_ID_TOKEN, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';
import { WEBAPI_PREFIX_TOKEN } from '@farris/ui-common';

import { FocusInvalidService } from '@farris/command-services';

import { LookupGridComponent } from '@farris/ui-lookup';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer4046zzpconfigcardBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer4046zzpconfigcardDGMOMGLSYMZZPPZRepository } from '../../models/dgmomglsymzzppzrepository';
import { Modalcontainer4046zzpconfigcardLangService } from '../../lang/lang-pipe';

import { Modalcontainer4046zzpconfigcardBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer4046zzpconfigcardBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'ZZPConfigcard-s4yq-component_zzpconfigcard_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer4046zzpconfigcardDGMOMGLSYMZZPPZRepository },
        Modalcontainer4046zzpconfigcardLangService,
        { provide: NAMESPACE, useValue: 'ZZPConfigcard-s4yq-component_zzpconfigcard' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer4046zzpconfigcardBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer4046zzpconfigcardBasicFormViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer4046zzpconfigcardBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        ]
})
export class Modalcontainer4046zzpconfigcardBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momComponentCategory_MomComponentCategory_MomComponentTypeName_fc85ba10_5ey8')
    momComponentCategory_MomComponentCategory_MomComponentTypeName_fc85ba10_5ey8: LookupGridComponent;
            
    @ViewChild('momPartCategory_MomPartCategory_MomPartType_05a6fca7_7nnx')
    momPartCategory_MomPartCategory_MomPartType_05a6fca7_7nnx: LookupGridComponent;
            
    @ViewChild('momStandardProcessId_MomStandardProcessId_MomProcessCode_d4a1053c_yod9')
    momStandardProcessId_MomStandardProcessId_MomProcessCode_d4a1053c_yod9: LookupGridComponent;
            
    @ViewChild('momFactoryId_MomFactoryId_MomFactoryName_99d1f3db_hubp')
    momFactoryId_MomFactoryId_MomFactoryName_99d1f3db_hubp: LookupGridComponent;
            
    @ViewChild('momQualityInspectionFormId_MomQualityInspectionForm_name_9ef41613_fqge')
    momQualityInspectionFormId_MomQualityInspectionForm_name_9ef41613_fqge: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer4046zzpconfigcardBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer4046zzpconfigcardLangService,
        private route: ActivatedRoute,
        private router: Router,
        private rootElement: ElementRef,
        private localizationService: LocalizationService,
        private frmI18nSettingService: FrmI18nSettingService,
        private focusInvalidService: FocusInvalidService,
        private componentManagerService: ComponentManagerService,
        private sanitizer: DomSanitizer,
        public injector: Injector
    ) {
        super(injector);
        this.lang = localStorage.getItem('languageCode') || "zh-CHS";
        this.viewModel.verifycationChanged.subscribe((verifyInformations: any) => {
            this.focusInvalidService.focusInvalidInput(verifyInformations, this.rootElement);
        });

        if (this.frmI18nSettingService) {
            const i18nSetting = this.frmI18nSettingService.getSetting();
            if (i18nSetting && i18nSetting.languages && i18nSetting.languages.length > 0) {
                i18nSetting.languages.forEach((item) => {
                    this.enabledLanguageList.push({
                        code: item.code,
                        name: item.name
                    });
                });
            } else {
                console.warn("get current enable languages is null. if this occurs,please ensure the form into the framework.");
                this.enabledLanguageList.push({ "code": "en", "name": "English" });
                this.enabledLanguageList.push({ "code": "zh-CHS", "name": "中文简体" });
            }
        }
    }
    ngOnInit() {
            
        if (this.keybindingService) {
            this.viewModel.keybindingMap.forEach((keyBinding, method) => {
                this.keybindingService.register(keyBinding, () => {
                    return this.viewModel[method]();
                });
            });
        }
        this.onFormLoad(); 
    }

    ngAfterViewInit(): void {
        super.ngAfterViewInit();
        this.componentManagerService.appendControl('momComponentCategory_MomComponentCategory_MomComponentTypeName_fc85ba10_5ey8', this.momComponentCategory_MomComponentCategory_MomComponentTypeName_fc85ba10_5ey8);
        this.componentManagerService.appendControl('momPartCategory_MomPartCategory_MomPartType_05a6fca7_7nnx', this.momPartCategory_MomPartCategory_MomPartType_05a6fca7_7nnx);
        this.componentManagerService.appendControl('momStandardProcessId_MomStandardProcessId_MomProcessCode_d4a1053c_yod9', this.momStandardProcessId_MomStandardProcessId_MomProcessCode_d4a1053c_yod9);
        this.componentManagerService.appendControl('momFactoryId_MomFactoryId_MomFactoryName_99d1f3db_hubp', this.momFactoryId_MomFactoryId_MomFactoryName_99d1f3db_hubp);
        this.componentManagerService.appendControl('momQualityInspectionFormId_MomQualityInspectionForm_name_9ef41613_fqge', this.momQualityInspectionFormId_MomQualityInspectionForm_name_9ef41613_fqge);
    }

    ngOnDestroy(): void {
        // 增加表单的自我销毁
        this.context.dispose && this.context.dispose();
        this.context = null;
        this.subscription = null;
        this.declaration = null;
        this.wizardSer = null;
        this.keybindingService = null;
        this.langService = null;
        this.route = null;
        this.router = null;
        this.rootElement = null;
        this.localizationService = null;
        this.frmI18nSettingService = null;
        
        this.focusInvalidService = null;
        this.sanitizer = null;
        this.injector = null;
        this.enabledLanguageList = [];

    }

    handleSizeChange(size: any) {
        this.size = size;
    } 

    public onFormLoad() {
    } 
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_4046_zzpconfigcard_Section/basic-form-section/mainTitle", this.lang, "填报信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_4046_zzpconfigcard_Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomComponentCategoryMomComponentCategoryMomComponentTypeNamefc85ba105ey8DialogTitle = this.langService.transform("modalcontainer_4046_zzpconfigcard_LookupEdit/momComponentCategory_MomComponentCategory_MomComponentTypeName_fc85ba10_5ey8/dialogTitle", this.lang, "");
    momComponentCategory_MomComponentCategory_MomComponentTypeName_fc85ba10_5ey8_PlaceHolder = this.langService.transform("modalcontainer_4046_zzpconfigcard_LookupEdit/momComponentCategory_MomComponentCategory_MomComponentTypeName_fc85ba10_5ey8/placeHolder", this.lang, "");
    momComponentCategory_MomComponentCategory_MomComponentTypeName_fc85ba10_5ey8QuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomPartCategoryMomPartCategoryMomPartType05a6fca77nnxDialogTitle = this.langService.transform("modalcontainer_4046_zzpconfigcard_LookupEdit/momPartCategory_MomPartCategory_MomPartType_05a6fca7_7nnx/dialogTitle", this.lang, "");
    momPartCategory_MomPartCategory_MomPartType_05a6fca7_7nnx_PlaceHolder = this.langService.transform("modalcontainer_4046_zzpconfigcard_LookupEdit/momPartCategory_MomPartCategory_MomPartType_05a6fca7_7nnx/placeHolder", this.lang, "");
    momPartCategory_MomPartCategory_MomPartType_05a6fca7_7nnxQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomStandardProcessIdMomStandardProcessIdMomProcessCoded4a1053cyod9DialogTitle = this.langService.transform("modalcontainer_4046_zzpconfigcard_LookupEdit/momStandardProcessId_MomStandardProcessId_MomProcessCode_d4a1053c_yod9/dialogTitle", this.lang, "");
    momStandardProcessId_MomStandardProcessId_MomProcessCode_d4a1053c_yod9_PlaceHolder = this.langService.transform("modalcontainer_4046_zzpconfigcard_LookupEdit/momStandardProcessId_MomStandardProcessId_MomProcessCode_d4a1053c_yod9/placeHolder", this.lang, "");
    momStandardProcessId_MomStandardProcessId_MomProcessCode_d4a1053c_yod9QuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomFactoryIdMomFactoryIdMomFactoryName99d1f3dbhubpDialogTitle = this.langService.transform("modalcontainer_4046_zzpconfigcard_LookupEdit/momFactoryId_MomFactoryId_MomFactoryName_99d1f3db_hubp/dialogTitle", this.lang, "");
    momFactoryId_MomFactoryId_MomFactoryName_99d1f3db_hubp_PlaceHolder = this.langService.transform("modalcontainer_4046_zzpconfigcard_LookupEdit/momFactoryId_MomFactoryId_MomFactoryName_99d1f3db_hubp/placeHolder", this.lang, "");
    momFactoryId_MomFactoryId_MomFactoryName_99d1f3db_hubpQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomQualityInspectionFormIdMomQualityInspectionFormname9ef41613fqgeDialogTitle = this.langService.transform("modalcontainer_4046_zzpconfigcard_LookupEdit/momQualityInspectionFormId_MomQualityInspectionForm_name_9ef41613_fqge/dialogTitle", this.lang, "");
    momQualityInspectionFormId_MomQualityInspectionForm_name_9ef41613_fqge_PlaceHolder = this.langService.transform("modalcontainer_4046_zzpconfigcard_LookupEdit/momQualityInspectionFormId_MomQualityInspectionForm_name_9ef41613_fqge/placeHolder", this.lang, "");
    momQualityInspectionFormId_MomQualityInspectionForm_name_9ef41613_fqgeQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    momProcessType_a5b13326_fyuvEnumData = [
        {
            "name": this.langService.transform("modalcontainer_4046_zzpconfigcard_EnumField/momProcessType_a5b13326_fyuv/enumData/0", this.lang, "热处理"),
            "value": "0"
        },
        {
            "name": this.langService.transform("modalcontainer_4046_zzpconfigcard_EnumField/momProcessType_a5b13326_fyuv/enumData/1", this.lang, "油漆"),
            "value": "1"
        },
        {
            "name": this.langService.transform("modalcontainer_4046_zzpconfigcard_EnumField/momProcessType_a5b13326_fyuv/enumData/2", this.lang, "水压"),
            "value": "2"
        },
        {
            "name": this.langService.transform("modalcontainer_4046_zzpconfigcard_EnumField/momProcessType_a5b13326_fyuv/enumData/3", this.lang, "气割"),
            "value": "3"
        },
        {
            "name": this.langService.transform("modalcontainer_4046_zzpconfigcard_EnumField/momProcessType_a5b13326_fyuv/enumData/4", this.lang, "加工坡口"),
            "value": "4"
        },
        {
            "name": this.langService.transform("modalcontainer_4046_zzpconfigcard_EnumField/momProcessType_a5b13326_fyuv/enumData/5", this.lang, "发运"),
            "value": "5"
        },
        {
            "name": this.langService.transform("modalcontainer_4046_zzpconfigcard_EnumField/momProcessType_a5b13326_fyuv/enumData/6", this.lang, "包装"),
            "value": "6"
        }
    ];
    momProcessType_a5b13326_fyuv_PlaceHolder = this.langService.transform("modalcontainer_4046_zzpconfigcard_EnumField/momProcessType_a5b13326_fyuv/placeHolder", this.lang, "");
    momZZPForm_48f896ed_9xmqEnumData = [
        {
            "name": this.langService.transform("modalcontainer_4046_zzpconfigcard_EnumField/momZZPForm_48f896ed_9xmq/enumData/0", this.lang, "机焊后管圈"),
            "value": "0"
        },
        {
            "name": this.langService.transform("modalcontainer_4046_zzpconfigcard_EnumField/momZZPForm_48f896ed_9xmq/enumData/1", this.lang, "弯管后管圈"),
            "value": "1"
        },
        {
            "name": this.langService.transform("modalcontainer_4046_zzpconfigcard_EnumField/momZZPForm_48f896ed_9xmq/enumData/2", this.lang, "装配管屏"),
            "value": "2"
        },
        {
            "name": this.langService.transform("modalcontainer_4046_zzpconfigcard_EnumField/momZZPForm_48f896ed_9xmq/enumData/3", this.lang, "热处理管屏"),
            "value": "3"
        },
        {
            "name": this.langService.transform("modalcontainer_4046_zzpconfigcard_EnumField/momZZPForm_48f896ed_9xmq/enumData/4", this.lang, "水压管屏"),
            "value": "4"
        },
        {
            "name": this.langService.transform("modalcontainer_4046_zzpconfigcard_EnumField/momZZPForm_48f896ed_9xmq/enumData/5", this.lang, "油包管屏"),
            "value": "5"
        },
        {
            "name": this.langService.transform("modalcontainer_4046_zzpconfigcard_EnumField/momZZPForm_48f896ed_9xmq/enumData/6", this.lang, "备料管段"),
            "value": "6"
        },
        {
            "name": this.langService.transform("modalcontainer_4046_zzpconfigcard_EnumField/momZZPForm_48f896ed_9xmq/enumData/7", this.lang, "共用段管圈"),
            "value": "7"
        },
        {
            "name": this.langService.transform("modalcontainer_4046_zzpconfigcard_EnumField/momZZPForm_48f896ed_9xmq/enumData/8", this.lang, "共用弯管"),
            "value": "8"
        },
        {
            "name": this.langService.transform("modalcontainer_4046_zzpconfigcard_EnumField/momZZPForm_48f896ed_9xmq/enumData/9", this.lang, "包装后管屏"),
            "value": "9"
        }
    ];
    momZZPForm_48f896ed_9xmq_PlaceHolder = this.langService.transform("modalcontainer_4046_zzpconfigcard_EnumField/momZZPForm_48f896ed_9xmq/placeHolder", this.lang, "");
    momStandardProcessId_MomStandardProcessId_MomProcessName_1d8f36fd_kyie_PlaceHolder = this.langService.transform("modalcontainer_4046_zzpconfigcard_TextBox/momStandardProcessId_MomStandardProcessId_MomProcessName_1d8f36fd_kyie/placeHolder", this.lang, "");
}