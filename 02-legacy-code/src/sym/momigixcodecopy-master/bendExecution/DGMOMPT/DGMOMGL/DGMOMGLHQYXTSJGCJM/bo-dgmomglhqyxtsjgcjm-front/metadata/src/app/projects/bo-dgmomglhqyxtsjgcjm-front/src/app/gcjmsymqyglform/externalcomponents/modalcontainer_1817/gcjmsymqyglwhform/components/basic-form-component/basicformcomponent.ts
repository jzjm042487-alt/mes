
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

import { Modalcontainer1817gcjmsymqyglwhformBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer1817gcjmsymqyglwhformGCJMSYMQYGLRepository } from '../../models/gcjmsymqyglrepository';
import { Modalcontainer1817gcjmsymqyglwhformLangService } from '../../lang/lang-pipe';

import { Modalcontainer1817gcjmsymqyglwhformBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer1817gcjmsymqyglwhformBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'GCJMSYMQYGLWHForm-yxf2-component_gcjmsymqyglwhform_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer1817gcjmsymqyglwhformGCJMSYMQYGLRepository },
        Modalcontainer1817gcjmsymqyglwhformLangService,
        { provide: NAMESPACE, useValue: 'GCJMSYMQYGLWHForm-yxf2-component_gcjmsymqyglwhform' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer1817gcjmsymqyglwhformBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer1817gcjmsymqyglwhformBasicFormViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer1817gcjmsymqyglwhformBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        ]
})
export class Modalcontainer1817gcjmsymqyglwhformBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momHead_3641ac1b_pncn')
    momHead_3641ac1b_pncn: LookupGridComponent;
            
    @ViewChild('momAssociatedPlant_MomAssociatedPlant_MomPlantName_2cd24a5a_5snw')
    momAssociatedPlant_MomAssociatedPlant_MomPlantName_2cd24a5a_5snw: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer1817gcjmsymqyglwhformBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer1817gcjmsymqyglwhformLangService,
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
        this.componentManagerService.appendControl('momHead_3641ac1b_pncn', this.momHead_3641ac1b_pncn);
        this.componentManagerService.appendControl('momAssociatedPlant_MomAssociatedPlant_MomPlantName_2cd24a5a_5snw', this.momAssociatedPlant_MomAssociatedPlant_MomPlantName_2cd24a5a_5snw);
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
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_1817_gcjmsymqyglwhform_Section/basic-form-section/mainTitle", this.lang, "填报信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_1817_gcjmsymqyglwhform_Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomHead3641ac1bpncnDialogTitle = this.langService.transform("modalcontainer_1817_gcjmsymqyglwhform_LookupEdit/momHead_3641ac1b_pncn/dialogTitle", this.lang, "");
    momHead_3641ac1b_pncn_PlaceHolder = this.langService.transform("modalcontainer_1817_gcjmsymqyglwhform_LookupEdit/momHead_3641ac1b_pncn/placeHolder", this.lang, "");
    momHead_3641ac1b_pncnQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomAssociatedPlantMomAssociatedPlantMomPlantName2cd24a5a5snwDialogTitle = this.langService.transform("modalcontainer_1817_gcjmsymqyglwhform_LookupEdit/momAssociatedPlant_MomAssociatedPlant_MomPlantName_2cd24a5a_5snw/dialogTitle", this.lang, "");
    momAssociatedPlant_MomAssociatedPlant_MomPlantName_2cd24a5a_5snw_PlaceHolder = this.langService.transform("modalcontainer_1817_gcjmsymqyglwhform_LookupEdit/momAssociatedPlant_MomAssociatedPlant_MomPlantName_2cd24a5a_5snw/placeHolder", this.lang, "");
    momAssociatedPlant_MomAssociatedPlant_MomPlantName_2cd24a5a_5snwQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    momRegionCode_f1c345f8_hzwl_PlaceHolder = this.langService.transform("modalcontainer_1817_gcjmsymqyglwhform_TextBox/momRegionCode_f1c345f8_hzwl/placeHolder", this.lang, "");
    momAreaName_eb226c02_1bf8_PlaceHolder = this.langService.transform("modalcontainer_1817_gcjmsymqyglwhform_TextBox/momAreaName_eb226c02_1bf8/placeHolder", this.lang, "");
}