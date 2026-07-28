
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

import { Modalcontainer6512gcjmhqygzzxwhsBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer6512gcjmhqygzzxwhsGCJMHQYGZZXGLRepository } from '../../models/gcjmhqygzzxglrepository';
import { Modalcontainer6512gcjmhqygzzxwhsLangService } from '../../lang/lang-pipe';

import { Modalcontainer6512gcjmhqygzzxwhsBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer6512gcjmhqygzzxwhsBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'GCJMhqyGZZXWHs-4n4i-component_gcjmhqygzzxwhs_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer6512gcjmhqygzzxwhsGCJMHQYGZZXGLRepository },
        Modalcontainer6512gcjmhqygzzxwhsLangService,
        { provide: NAMESPACE, useValue: 'GCJMhqyGZZXWHs-4n4i-component_gcjmhqygzzxwhs' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer6512gcjmhqygzzxwhsBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer6512gcjmhqygzzxwhsBasicFormViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer6512gcjmhqygzzxwhsBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        ]
})
export class Modalcontainer6512gcjmhqygzzxwhsBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momMomAssociatedArea_MomMomAssociatedArea_MomAreaName_99ca0e82_qqs7')
    momMomAssociatedArea_MomMomAssociatedArea_MomAreaName_99ca0e82_qqs7: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer6512gcjmhqygzzxwhsBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer6512gcjmhqygzzxwhsLangService,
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
        this.componentManagerService.appendControl('momMomAssociatedArea_MomMomAssociatedArea_MomAreaName_99ca0e82_qqs7', this.momMomAssociatedArea_MomMomAssociatedArea_MomAreaName_99ca0e82_qqs7);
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
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_6512_gcjmhqygzzxwhs_Section/basic-form-section/mainTitle", this.lang, "填报信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_6512_gcjmhqygzzxwhs_Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomMomAssociatedAreaMomMomAssociatedAreaMomAreaName99ca0e82qqs7DialogTitle = this.langService.transform("modalcontainer_6512_gcjmhqygzzxwhs_LookupEdit/momMomAssociatedArea_MomMomAssociatedArea_MomAreaName_99ca0e82_qqs7/dialogTitle", this.lang, "");
    momMomAssociatedArea_MomMomAssociatedArea_MomAreaName_99ca0e82_qqs7_PlaceHolder = this.langService.transform("modalcontainer_6512_gcjmhqygzzxwhs_LookupEdit/momMomAssociatedArea_MomMomAssociatedArea_MomAreaName_99ca0e82_qqs7/placeHolder", this.lang, "");
    momMomAssociatedArea_MomMomAssociatedArea_MomAreaName_99ca0e82_qqs7QuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    momMaterialPreparationCenter_dcf8fad6_kne7EnumData = [
        {
            "name": this.langService.transform("modalcontainer_6512_gcjmhqygzzxwhs_RadioGroup/momMaterialPreparationCenter_dcf8fad6_kne7/0", this.lang, "是"),
            "value": "0"
            
        },
        {
            "name": this.langService.transform("modalcontainer_6512_gcjmhqygzzxwhs_RadioGroup/momMaterialPreparationCenter_dcf8fad6_kne7/1", this.lang, "否"),
            "value": "1"
            
        }
    ]
    momWorkCenterType_acf15b79_fyboEnumData = [
        {
            "name": this.langService.transform("modalcontainer_6512_gcjmhqygzzxwhs_EnumField/momWorkCenterType_acf15b79_fybo/enumData/0", this.lang, "机器人工作中心"),
            "value": "0"
        },
        {
            "name": this.langService.transform("modalcontainer_6512_gcjmhqygzzxwhs_EnumField/momWorkCenterType_acf15b79_fybo/enumData/1", this.lang, "人工工作中心"),
            "value": "1"
        }
    ];
    momWorkCenterType_acf15b79_fybo_PlaceHolder = this.langService.transform("modalcontainer_6512_gcjmhqygzzxwhs_EnumField/momWorkCenterType_acf15b79_fybo/placeHolder", this.lang, "");
    momWorkCenterCode_f19a80cd_qamy_PlaceHolder = this.langService.transform("modalcontainer_6512_gcjmhqygzzxwhs_TextBox/momWorkCenterCode_f19a80cd_qamy/placeHolder", this.lang, "");
    momWorkCenterName_7c3132bd_fh6z_PlaceHolder = this.langService.transform("modalcontainer_6512_gcjmhqygzzxwhs_TextBox/momWorkCenterName_7c3132bd_fh6z/placeHolder", this.lang, "");
}